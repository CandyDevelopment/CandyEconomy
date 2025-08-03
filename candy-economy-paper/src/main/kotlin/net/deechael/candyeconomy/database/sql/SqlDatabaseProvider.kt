package net.deechael.candyeconomy.database.sql

import com.zaxxer.hikari.HikariDataSource
import net.deechael.candyeconomy.database.DatabaseProvider
import net.deechael.candyeconomy.database.dao.EconomyAccountDao
import net.deechael.candyeconomy.database.sql.dao.SqlEconomyAccountDao
import net.deechael.candyeconomy.database.sql.table.EconomyAccountTable
import org.jetbrains.exposed.sql.Database
import java.util.UUID
import org.jetbrains.exposed.sql.transactions.transaction as exposedTransaction

abstract class SqlDatabaseProvider : DatabaseProvider {

    internal var dataSource: HikariDataSource? = null
    internal var database: Database? = null

    override fun findAccount(uuid: UUID): EconomyAccountDao? {
        return transaction {
            SqlEconomyAccountDao.find {
                EconomyAccountTable.uuid eq uuid
            }.firstOrNull()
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

}