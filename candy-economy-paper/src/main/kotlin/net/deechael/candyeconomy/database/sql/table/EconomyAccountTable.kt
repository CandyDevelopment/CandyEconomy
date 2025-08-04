package net.deechael.candyeconomy.database.sql.table

import kotlinx.serialization.json.Json
import net.deechael.candyeconomy.database.sql.json.Currencies
import org.jetbrains.exposed.dao.id.IntIdTable
import org.jetbrains.exposed.sql.json.json

object EconomyAccountTable : IntIdTable("candyeconomy_economy_accounts") {

    private val JSON = Json {
        encodeDefaults = true
        ignoreUnknownKeys = true
        explicitNulls = true
    }

    val uuid = uuid("account_uuid")
    val name = text("account_name")

    val isPlayer = bool("is_player")

    val currencies = json(
        "account_currencies",
        JSON,
        Currencies.serializer()
    ).default(Currencies())

}