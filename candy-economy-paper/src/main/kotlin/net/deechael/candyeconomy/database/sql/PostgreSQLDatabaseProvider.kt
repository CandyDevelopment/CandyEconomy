package net.deechael.candyeconomy.database.sql

import net.deechael.candyeconomy.database.sql.SqlDatabaseProvider
import net.deechael.candyeconomy.plugin.CandyEconomyPaperPlugin
import org.jetbrains.exposed.sql.Database

object PostgreSQLDatabaseProvider : SqlDatabaseProvider() {

    override fun connect() {
        val dataSource = CandyEconomyPaperPlugin.configuration.postgresqlConnectionInfo.buildPostgreSQLDataSource()
        this.dataSource = dataSource
        this.database = Database.connect(dataSource)
    }

}