package net.deechael.candyeconomy.database.sql.dao

import net.deechael.candyeconomy.database.CandyEconomyDatabaseManager
import net.deechael.candyeconomy.database.dao.EconomyAccountDao
import net.deechael.candyeconomy.database.sql.table.EconomyAccountTable
import org.jetbrains.exposed.dao.IntEntity
import org.jetbrains.exposed.dao.IntEntityClass
import org.jetbrains.exposed.dao.id.EntityID
import java.util.UUID

class SqlEconomyAccountDao(id: EntityID<Int>) : IntEntity(id), EconomyAccountDao {

    companion object : IntEntityClass<SqlEconomyAccountDao>(EconomyAccountTable)

    override var uuid: UUID by EconomyAccountTable.uuid
    override var name: String by EconomyAccountTable.name

    override fun refresh() {
        CandyEconomyDatabaseManager.databaseTransaction {
            // specific parameters to ensure invoking functions provided by IntEntity class
            this.refresh(false)
        }
    }

    override fun flush() {
        CandyEconomyDatabaseManager.databaseTransaction {
            // specific parameters to ensure invoking functions provided by IntEntity class
            this.flush(null)
        }
    }

}