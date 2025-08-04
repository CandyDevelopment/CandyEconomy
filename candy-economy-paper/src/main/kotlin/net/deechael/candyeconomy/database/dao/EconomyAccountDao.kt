package net.deechael.candyeconomy.database.dao

import java.math.BigDecimal
import java.util.*

interface EconomyAccountDao {

    val uuid: UUID
    var name: String

    suspend fun hasCurrency(currency: String): Boolean
    suspend fun hasEnoughCurrency(currency: String, value: BigDecimal): Boolean
    suspend fun getCurrency(currency: String): BigDecimal
    suspend fun setCurrency(currency: String, value: BigDecimal)
    suspend fun addCurrency(currency: String, value: BigDecimal)
    suspend fun removeCurrency(currency: String, value: BigDecimal)

    fun refreshEconomy()
    fun flushEconomy()
    fun deleteAccount()

}