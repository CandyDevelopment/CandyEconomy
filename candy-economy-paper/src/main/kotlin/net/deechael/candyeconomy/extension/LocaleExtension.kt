package net.deechael.candyeconomy.extension

import java.util.*

fun Locale.toStringTag(): String {
    return buildString {
        append(language.lowercase())
        if (country.isNotEmpty()) {
            append('_')
            append(country.lowercase())
        }
    }
}