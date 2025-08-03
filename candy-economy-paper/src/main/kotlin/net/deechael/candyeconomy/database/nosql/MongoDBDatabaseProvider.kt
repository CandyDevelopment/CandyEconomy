package net.deechael.candyeconomy.database.nosql

import com.mongodb.kotlin.client.coroutine.MongoClient
import net.deechael.candyeconomy.plugin.CandyEconomyPaperPlugin

object MongoDBDatabaseProvider {

    fun connect() {
        val connectionInfo = CandyEconomyPaperPlugin.configuration.mongodbConnectionInfo
        val connectString = connectionInfo.url
            .replace("%username%", connectionInfo.username)
            .replace("%password%", connectionInfo.password)
            .replace("%host%", connectionInfo.host)
            .replace("%port%", connectionInfo.port.toString())

        val client = MongoClient.Factory.create(connectString)
        val database = client.getDatabase(connectionInfo.database)
    }

}