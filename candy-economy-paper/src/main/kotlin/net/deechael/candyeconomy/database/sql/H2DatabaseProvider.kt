package net.deechael.candyeconomy.database.sql

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import org.jetbrains.exposed.sql.Database
import java.io.File

object H2DatabaseProvider : SqlDatabaseProvider() {

    override fun connect() {
        val config = HikariConfig()

        config.driverClassName = "org.h2.Driver"
        config.jdbcUrl = "jdbc:h2:${File(CandyEconomyPlugin.dataFolder, "storage.db")}"
        config.poolName = "CandyEconomy H2 Connection Pool"

        val dataSource = HikariDataSource(config)
        this.dataSource = dataSource
        this.database = Database.connect(dataSource)
    }

}