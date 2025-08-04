package net.deechael.candyeconomy.database.sql

import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import org.jetbrains.exposed.sql.Database

object MariaDBDatabaseProvider : SqlDatabaseProvider() {

    override fun connect() {
        val dataSource = CandyEconomyPlugin.configuration.mariadbConnectionInfo.buildMariaDBDataSource()
        this.dataSource = dataSource
        this.database = Database.connect(dataSource)
    }

}