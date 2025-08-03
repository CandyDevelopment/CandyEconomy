package net.deechael.candyeconomy.dsl

import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

class JsonObjectBuilder {
    
    internal val content: MutableMap<String, JsonElement> = mutableMapOf()
    
    infix fun String.eq(value: JsonElement) {
        content[this] = value
    }
    
    infix fun String.eq(value: String) {
        content[this] = JsonPrimitive(value)
    }
    
    infix fun String.eq(value: Boolean) {
        content[this] = JsonPrimitive(value)
    }
    
    infix fun String.eq(value: Number) {
        content[this] = JsonPrimitive(value)
    }

    infix fun String.eq(value: Iterable<JsonElement>) {
        content[this] = JsonArray(
            value.toList()
        )
    }
    
    fun build(): JsonObject = JsonObject(content)
    
}

fun jsonObject(builder: JsonObjectBuilder.() -> Unit): JsonObject {
    return JsonObjectBuilder().apply(builder).build()
}