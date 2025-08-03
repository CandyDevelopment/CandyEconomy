package net.deechael.candyeconomy.database

import net.deechael.candyeconomy.database.dao.EconomyAccountDao
import java.util.UUID

interface DatabaseProvider {

    fun findAccount(uuid: UUID): EconomyAccountDao?

    fun connect()

    fun disconnect()

    fun <T> transaction(block: () -> T): T

}