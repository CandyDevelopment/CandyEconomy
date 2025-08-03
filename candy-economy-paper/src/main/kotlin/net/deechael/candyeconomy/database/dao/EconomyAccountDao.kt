package net.deechael.candyeconomy.database.dao

import java.util.UUID

interface EconomyAccountDao {

    var uuid: UUID
    var name: String

    fun refresh()
    fun flush()
    fun delete()

}