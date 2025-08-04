package net.deechael.candyeconomy.database.sql.table

import org.jetbrains.exposed.sql.Table

object QueryTemporaryTable : Table("candyeconomy_query_temp") {

    val uuid = uuid("uuid").nullable()

}