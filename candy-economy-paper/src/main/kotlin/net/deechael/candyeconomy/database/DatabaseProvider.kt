package net.deechael.candyeconomy.database

import net.deechael.candyeconomy.database.dao.EconomyAccountDao
import java.util.*

interface DatabaseProvider {

    fun listAccountUuidAndNames(): Map<UUID, String>

    fun listAccount(): List<EconomyAccountDao>

    fun findAccount(uuid: UUID): EconomyAccountDao?

    fun connect()

    fun disconnect()

    fun <T> transaction(block: () -> T): T

}