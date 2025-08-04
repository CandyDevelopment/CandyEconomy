package net.deechael.candyeconomy.configuration

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CandyEconomyConfiguration(
    val fallbackLocale: String = "en_us",
    val currencyFormat: String = "<value:'#.00'> <currency_name>",
    val defaultCurrencyId: String = "coin",
    val defaultCurrencyNamePlural: String = "currency.default.name.plural",
    val defaultCurrencyNameSingular: String = "currency.default.name.singular",
    val defaultCurrencyIcon: String = "💴",
    val features: Features = Features(),
    val extraCurrency: List<ExtraCurrency> = listOf(
        ExtraCurrency(
            enable = false,
            id = "dollar",
            namePlural = "dollars",
            nameSingular = "dollar",
            icon = "$"
        )
    ),
    val cacheStrategy: CacheStrategy = CacheStrategy.None,
    val broadcastStrategy: BroadcastStrategy = BroadcastStrategy.None,
    val storageStrategy: StorageStrategy = StorageStrategy.Local,
    val mysqlConnectionInfo: SqlDatabaseConnectionInfo = DefaultMySQLDatabaseConnectionInfo,
    val mariadbConnectionInfo: SqlDatabaseConnectionInfo = DefaultMariaDBDatabaseConnectionInfo,
    val postgresqlConnectionInfo: SqlDatabaseConnectionInfo = DefaultPostgreSQlDatabaseConnectionInfo,
    val mongodbConnectionInfo: NosqlDatabaseConnectionInfo = DefualtMongoDBDatabaseConnectionInfo
)

@Serializable
data class Features(
    val multiCurrency: Boolean = false,
    val bank: Boolean = false
)

@Serializable
data class ExtraCurrency(
    val enable: Boolean,
    val id: String,
    val namePlural: String,
    val nameSingular: String,
    val icon: String
)

@Serializable
enum class CacheStrategy {

    @SerialName("none")
    None,

    @SerialName("memory")
    Memory,

    @SerialName("redis")
    Redis,

    @SerialName("mixed")
    Mixed;

}

@Serializable
enum class BroadcastStrategy {

    @SerialName("none")
    None,

    @SerialName("plugin")
    Plugin,

    @SerialName("rocketmq")
    RocketMQ,

    @SerialName("kafka")
    Kafka;

}

@Serializable
enum class StorageStrategy {

    @SerialName("local")
    Local,

    @SerialName("mysql")
    MySQL,

    @SerialName("mariadb")
    MariaDB,

    @SerialName("postgresql")
    PostgreSQL,

    @SerialName("mongodb")
    MongoDB;

}

private val DefaultMySQLDatabaseConnectionInfo = SqlDatabaseConnectionInfo(
    "127.0.0.1",
    3306,
    "root",
    "123456",
    "database",
    600000,
    "jdbc:mysql://%host%:%port%/%database%?autoReconnect=true&zeroDateTimeBehavior=convertToNull"
)

private val DefaultMariaDBDatabaseConnectionInfo = SqlDatabaseConnectionInfo(
    "127.0.0.1",
    3306,
    "root",
    "123456",
    "database",
    600000,
    "jdbc:mariadb://%host%:%port%/%database%?autoReconnect=true&zeroDateTimeBehavior=convertToNull"
)

private val DefaultPostgreSQlDatabaseConnectionInfo = SqlDatabaseConnectionInfo(
    "127.0.0.1",
    5432,
    "root",
    "123456",
    "database",
    600000,
    "jdbc:postgresql://%host%:%port%/%database%?autoReconnect=true&zeroDateTimeBehavior=convertToNull"
)

private val DefualtMongoDBDatabaseConnectionInfo = NosqlDatabaseConnectionInfo(
    "127.0.0.1",
    27017,
    "username",
    "123456",
    "database",
    "mongodb+srv://%username%:%password%@%host%:%port%/?retryWrites=true&w=majority"
)

@Serializable
data class NosqlDatabaseConnectionInfo(
    val host: String,
    val port: Int,
    val username: String,
    val database: String,
    val password: String,
    val url: String
)

@Serializable
data class SqlDatabaseConnectionInfo(
    val host: String,
    val port: Int,
    val username: String,
    val password: String,
    val database: String,
    val maxLifeTime: Long,
    val jdbcUrl: String,
) {

    fun buildHikariConfig(): HikariConfig {
        val config = HikariConfig()
        config.username = this.username
        config.password = this.password

        config.driverClassName = "org.postgresql.Driver"
        config.jdbcUrl = this.jdbcUrl.replace("%host%", host)
            .replace("%port%", "${this.port}")
            .replace("%database%", this.database)

        config.addDataSourceProperty("cachePrepStmts", "true")
        config.addDataSourceProperty("prepStmtCacheSize", "250")
        config.addDataSourceProperty("prepStmtCacheSqlLimit", "2048")

        config.maxLifetime = this.maxLifeTime
        return config
    }

    fun buildMySQLDataSource(): HikariDataSource {
        return HikariDataSource(
            buildHikariConfig()
                .apply {
                    poolName = "CandyEconomy MySQL Connection Pool"
                    driverClassName = "com.mysql.jdbc.Driver"
                }
        )
    }

    fun buildMariaDBDataSource(): HikariDataSource {
        return HikariDataSource(
            buildHikariConfig()
                .apply {
                    poolName = "CandyEconomy MariaDB Connection Pool"
                    driverClassName = "org.mariadb.jdbc.Driver"
                }
        )
    }

    fun buildPostgreSQLDataSource(): HikariDataSource {
        return HikariDataSource(
            buildHikariConfig()
                .apply {
                    poolName = "CandyEconomy PostgreSQL Connection Pool"
                    driverClassName = "org.postgresql.Driver"
                }
        )
    }

    fun verifyMySQL(): Boolean {
        try {
            val dataSource = this.buildMySQLDataSource()
            dataSource.connection.close()
            dataSource.close()
            return true
        } catch (e: Exception) {
            return false
        }
    }

    fun verifyMariaDB(): Boolean {
        try {
            val dataSource = this.buildMariaDBDataSource()
            dataSource.connection.close()
            dataSource.close()
            return true
        } catch (e: Exception) {
            return false
        }
    }

    fun verifyPostgreSQL(): Boolean {
        try {
            val dataSource = this.buildPostgreSQLDataSource()
            dataSource.connection.close()
            dataSource.close()
            return true
        } catch (e: Exception) {
            return false
        }
    }

}