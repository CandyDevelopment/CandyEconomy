package net.deechael.candyeconomy.database

import net.deechael.candyeconomy.configuration.StorageStrategy
import net.deechael.candyeconomy.database.sql.H2DatabaseProvider
import net.deechael.candyeconomy.database.sql.MariaDBDatabaseProvider
import net.deechael.candyeconomy.database.sql.MySQLDatabaseProvider
import net.deechael.candyeconomy.database.sql.PostgreSQLDatabaseProvider
import net.deechael.candyeconomy.plugin.CandyEconomyPlugin

object CandyEconomyDatabaseManager {

    private var _databaseProvider: DatabaseProvider? = null
    val databaseProvider: DatabaseProvider
        get() = this._databaseProvider!!

    fun enable() {
        this._databaseProvider = when (CandyEconomyPlugin.configuration.storageStrategy) {
            StorageStrategy.Local -> H2DatabaseProvider
            StorageStrategy.MySQL -> MySQLDatabaseProvider
            StorageStrategy.MariaDB -> MariaDBDatabaseProvider
            StorageStrategy.PostgreSQL -> PostgreSQLDatabaseProvider
            StorageStrategy.MongoDB -> TODO()
        }
        this._databaseProvider?.connect()
    }

    fun disable() {
        this._databaseProvider?.disconnect()
    }

    fun <T> databaseTransaction(block: () -> T): T {
        return this.databaseProvider.transaction(block)
    }

}