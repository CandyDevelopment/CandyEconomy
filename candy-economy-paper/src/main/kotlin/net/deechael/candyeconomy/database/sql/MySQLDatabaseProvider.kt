package net.deechael.candyeconomy.database.sql

import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import org.jetbrains.exposed.sql.Database

object MySQLDatabaseProvider : SqlDatabaseProvider() {

    override fun connect() {
        val dataSource = CandyEconomyPlugin.configuration.mysqlConnectionInfo.buildMySQLDataSource()
        this.dataSource = dataSource
        this.database = Database.connect(dataSource)
    }

}