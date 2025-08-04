package net.deechael.candyeconomy.database.sql

import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import org.jetbrains.exposed.sql.Database

object PostgreSQLDatabaseProvider : SqlDatabaseProvider() {

    override fun connect() {
        val dataSource = CandyEconomyPlugin.configuration.postgresqlConnectionInfo.buildPostgreSQLDataSource()
        this.dataSource = dataSource
        this.database = Database.connect(dataSource)
    }

}