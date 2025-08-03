package net.deechael.candyeconomy.database

object CandyEconomyDatabaseManager {

    val databaseProvider: DatabaseProvider
        get() = TODO()

    fun <T> databaseTransaction(block: () -> T): T {
        TODO()
    }

}