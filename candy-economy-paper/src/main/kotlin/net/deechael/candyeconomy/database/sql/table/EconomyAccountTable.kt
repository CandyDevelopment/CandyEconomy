package net.deechael.candyeconomy.database.sql.table

import org.jetbrains.exposed.dao.id.IntIdTable

object EconomyAccountTable : IntIdTable("candyeconomy_economy_accounts") {

    val uuid = uuid("account_uuid")
    val name = text("account_name")

    val currency = decimal("default_currency", 40, 10)


}