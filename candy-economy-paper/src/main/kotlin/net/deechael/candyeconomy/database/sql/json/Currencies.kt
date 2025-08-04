package net.deechael.candyeconomy.database.sql.json

import kotlinx.serialization.Serializable

@Serializable
data class Currencies(
    val currencies: Map<String, String> = mapOf()
)
