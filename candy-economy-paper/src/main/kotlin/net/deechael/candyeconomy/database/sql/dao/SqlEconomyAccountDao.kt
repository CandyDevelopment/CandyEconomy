package net.deechael.candyeconomy.database.sql.dao

import net.deechael.candyeconomy.database.CandyEconomyDatabaseManager
import net.deechael.candyeconomy.database.dao.EconomyAccountDao
import net.deechael.candyeconomy.database.sql.json.Currencies
import net.deechael.candyeconomy.database.sql.table.EconomyAccountTable
import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import org.jetbrains.exposed.dao.IntEntity
import org.jetbrains.exposed.dao.IntEntityClass
import org.jetbrains.exposed.dao.id.EntityID
import java.math.BigDecimal
import java.util.*

class SqlEconomyAccountDao(id: EntityID<Int>) : IntEntity(id), EconomyAccountDao {

    companion object : IntEntityClass<SqlEconomyAccountDao>(EconomyAccountTable) {

        private var internalCallingNew: Boolean = false

        override fun new(id: Int?, init: SqlEconomyAccountDao.() -> Unit): SqlEconomyAccountDao {
            if (!this.internalCallingNew)
                throw IllegalAccessException("Only internal functions can call new directly")
            this.internalCallingNew = false
            return super.new(id, init)
        }

        private fun newEconomyAccount(uuid: UUID, name: String, isPlayer: Boolean): EconomyAccountDao {
            this.internalCallingNew = true
            return this.new {
                this.sqlUuid = uuid
                this.sqlName = name
                this.sqlIsPlayer = isPlayer
            }
        }

        fun newBankEconomyAccount(uuid: UUID, name: String): EconomyAccountDao {
            return this.newEconomyAccount(uuid, name, false)
        }

        fun newPlayerEconomyAccount(uuid: UUID, name: String): EconomyAccountDao {
            return this.newEconomyAccount(uuid, name, true)
        }

    }

    // only internal can modify
    internal var sqlUuid: UUID by EconomyAccountTable.uuid
    internal var sqlName: String by EconomyAccountTable.name
    internal var sqlIsPlayer: Boolean by EconomyAccountTable.isPlayer
    internal var sqlCurrencies: Currencies by EconomyAccountTable.currencies

    internal var deleted: Boolean = false

    override val uuid: UUID
        get() {
            if (this.deleted)
                throw IllegalAccessException("This dao has been deleted")
            return this.sqlUuid
        }
    override var name: String
        get() {
            if (this.deleted)
                throw IllegalAccessException("This dao has been deleted")
            this.refreshEconomy()
            return this.sqlName
        }
        set(value) {
            if (this.deleted)
                throw IllegalAccessException("This dao has been deleted")
            this.sqlName = value
            this.flushEconomy()
        }

    override suspend fun hasCurrency(currency: String): Boolean {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        return CandyEconomyPlugin.queuedScheduler.execute {
            this.hasEnoughCurrency(currency, 0.toBigDecimal())
        }
    }

    override suspend fun hasEnoughCurrency(currency: String, value: BigDecimal): Boolean {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        return CandyEconomyPlugin.queuedScheduler.execute {
            this.refreshEconomy()
            val currencyValue = this.sqlCurrencies.currencies[currency]
            currencyValue != null && currencyValue.toBigDecimal() > value
        }
    }

    override suspend fun getCurrency(currency: String): BigDecimal {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        return CandyEconomyPlugin.queuedScheduler.execute {
            this.refreshEconomy()
            this.sqlCurrencies.currencies[currency]?.toBigDecimal() ?: 0.toBigDecimal()
        }
    }

    override suspend fun setCurrency(currency: String, value: BigDecimal) {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        CandyEconomyPlugin.queuedScheduler.execute {
            this.refreshEconomy()
            val newMap = this.sqlCurrencies.currencies.toMutableMap()
            newMap[currency] = value.toPlainString()
            this.sqlCurrencies = Currencies(newMap.toMap())
            this.flushEconomy()
        }
    }

    override suspend fun addCurrency(currency: String, value: BigDecimal) {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        CandyEconomyPlugin.queuedScheduler.execute {
            this.refreshEconomy()
            val newMap = this.sqlCurrencies.currencies.toMutableMap()
            newMap[currency] = ((this.sqlCurrencies.currencies[currency] ?: "").toBigDecimal() + value).toPlainString()
            this.sqlCurrencies = Currencies(newMap.toMap())
            this.flushEconomy()
        }
    }

    override suspend fun removeCurrency(currency: String, value: BigDecimal) {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        CandyEconomyPlugin.queuedScheduler.execute {
            this.refreshEconomy()
            if (!this.sqlCurrencies.currencies.containsKey(currency))
                return@execute
            val newMap = this.sqlCurrencies.currencies.toMutableMap()
            newMap.remove(currency)
            this.sqlCurrencies = Currencies(newMap.toMap())
            this.flushEconomy()
        }
    }

    override fun refreshEconomy() {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        CandyEconomyDatabaseManager.databaseTransaction {
            // specific parameters to ensure invoking functions provided by IntEntity class
            this.refresh(false)
        }
    }

    override fun flushEconomy() {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        CandyEconomyDatabaseManager.databaseTransaction {
            // specific parameters to ensure invoking functions provided by IntEntity class
            this.flush(null)
        }
    }

    override fun deleteAccount() {
        if (this.deleted)
            return
        CandyEconomyDatabaseManager.databaseTransaction {
            this.delete()
        }
    }

    // override exposed delete function to update field
    override fun delete() {
        if (this.deleted)
            throw IllegalAccessException("This dao has been deleted")
        this.deleted = true
        super.delete()
    }

}