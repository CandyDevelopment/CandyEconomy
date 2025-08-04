package net.deechael.candyeconomy.database.sql

import com.zaxxer.hikari.HikariDataSource
import net.deechael.candyeconomy.database.DatabaseProvider
import net.deechael.candyeconomy.database.dao.EconomyAccountDao
import net.deechael.candyeconomy.database.sql.dao.SqlEconomyAccountDao
import net.deechael.candyeconomy.database.sql.table.EconomyAccountTable
import net.deechael.candyeconomy.database.sql.table.QueryTemporaryTable
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import java.lang.ref.Reference
import java.lang.ref.ReferenceQueue
import java.lang.ref.WeakReference
import java.util.*
import java.util.concurrent.ConcurrentHashMap
import org.jetbrains.exposed.sql.transactions.transaction as exposedTransaction

abstract class SqlDatabaseProvider : DatabaseProvider {

    private val cache = ConcurrentHashMap<UUID, EconomyAccountWeakReference>()
    private val referenceQueue = ReferenceQueue<EconomyAccountDao>()

    internal var dataSource: HikariDataSource? = null
    internal var database: Database? = null

    override fun listAccountUuidAndNames(): Map<UUID, String> {
        return this.transaction {
            SqlEconomyAccountDao.all()
                .map {
                    it.uuid to it.name
                }
                .associate { it }
        }
    }

    override fun listAccount(): List<EconomyAccountDao> {
        cleanUpQueue()
        return synchronized(this) {
            run {
                val cached = this.cache.values.mapNotNull { it.get() }
                val notCached = this.transaction {
                    if (cached.isEmpty()) {
                        SqlEconomyAccountDao.all()
                    } else if (this == H2DatabaseProvider || this == PostgreSQLDatabaseProvider) {
                        SqlEconomyAccountDao.find {
                            EconomyAccountTable.uuid neq anyFrom(cache.values.mapNotNull { it.get()?.uuid })
                        }
                    } else {
                        SchemaUtils.create(QueryTemporaryTable)
                        cache.values.mapNotNull { it.get()?.uuid }.chunked(1000) { chunk ->
                            QueryTemporaryTable.batchInsert(chunk) { uuid ->
                                this[QueryTemporaryTable.uuid] = uuid
                            }
                        }

                        val result = SqlEconomyAccountDao.wrapRows(
                            EconomyAccountTable
                                .leftJoin(
                                    QueryTemporaryTable,
                                    { EconomyAccountTable.uuid },
                                    { QueryTemporaryTable.uuid }
                                )
                                .select(
                                    QueryTemporaryTable.uuid eq null
                                )
                        )

                        SchemaUtils.drop(QueryTemporaryTable)

                        result
                    }
                }.toList()

                for (account in notCached) {
                    val ref = EconomyAccountWeakReference(account, referenceQueue, account.uuid)
                    cache[account.uuid] = ref
                }

                buildList {
                    this.addAll(cached)
                    this.addAll(notCached)
                }
            }
        }
    }

    override fun findAccount(uuid: UUID): EconomyAccountDao? {
        cleanUpQueue()
        return cache[uuid]?.get() ?: synchronized(this) {
            cache[uuid]?.get() ?: run {
                val newAccount = transaction {
                    SqlEconomyAccountDao.find {
                        EconomyAccountTable.uuid eq uuid
                    }.firstOrNull()
                }
                if (newAccount != null) {
                    val ref = EconomyAccountWeakReference(newAccount, referenceQueue, uuid)
                    cache[uuid] = ref
                    newAccount
                } else {
                    null
                }
            }
        }
    }

    override fun disconnect() {
        this.dataSource?.close()
        this.dataSource = null
        this.database = null
    }

    override fun <T> transaction(block: () -> T): T {
        return if (this.database != null) {
            exposedTransaction(this.database) {
                block()
            }
        } else {
            this.connect() // try again
            if (this.database != null) {
                exposedTransaction(this.database) {
                    block()
                }
            } else {
                block()
            }
        }
    }

    private fun cleanUpQueue() {
        var ref: Reference<out EconomyAccountDao>?
        while (referenceQueue.poll().also { ref = it } != null) {
            ref as EconomyAccountWeakReference
            if (ref === cache[ref.uuid]) {
                cache.remove(ref.uuid)
            }
        }
    }

    private inner class EconomyAccountWeakReference(
        referent: EconomyAccountDao,
        queue: ReferenceQueue<EconomyAccountDao>,
        val uuid: UUID
    ) : WeakReference<EconomyAccountDao>(referent, queue)

}