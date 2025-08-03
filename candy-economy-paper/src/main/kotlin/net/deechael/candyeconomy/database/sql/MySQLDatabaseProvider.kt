package net.deechael.candyeconomy.database.sql

import net.deechael.candyeconomy.database.sql.SqlDatabaseProvider
import net.deechael.candyeconomy.plugin.CandyEconomyPaperPlugin
import org.jetbrains.exposed.sql.Database

object MySQLDatabaseProvider : SqlDatabaseProvider() {

    override fun connect() {
        val dataSource = CandyEconomyPaperPlugin.configuration.mysqlConnectionInfo.buildMySQLDataSource()
        this.dataSource = dataSource
        this.database = Database.connect(dataSource)
    }

}