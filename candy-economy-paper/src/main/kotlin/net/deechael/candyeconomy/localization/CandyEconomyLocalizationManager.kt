@file:OptIn(ExperimentalSerializationApi::class)

package net.deechael.candyeconomy.localization

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.*
import net.deechael.candyeconomy.dsl.jsonObject
import net.deechael.candyeconomy.extension.toStringTag
import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.*

object CandyEconomyLocalizationManager {

    private val defaultLocalizationContents = jsonObject {
        "currency.default.name.singular" to "coin"
        "currency.default.name.plural" to "coins"
    }

    private val builtinSupportedLocalizations = listOf(
        "en_us",
        "zh_cn"
    )

    private val loadedLocalizationContents: MutableMap<String, JsonObject> = mutableMapOf()
    private var fallbackContents = defaultLocalizationContents

    private val json = Json {
        prettyPrint = true
        encodeDefaults = true
        ignoreUnknownKeys = true
        explicitNulls = true
    }

    fun reload() {
        this.loadedLocalizationContents.clear()
        for (builtinSupported in this.builtinSupportedLocalizations) {
            CandyEconomyPlugin.plugin.saveResource("locale/$builtinSupported.json", false)
        }
        val localeFiles = File(CandyEconomyPlugin.dataFolder, "locale").listFiles()
        if (localeFiles == null || localeFiles.isEmpty())
            return
        for (file in localeFiles) {
            val builtinResource = CandyEconomyPlugin.plugin.getResource("locale/${file.name}")
            val defaultContents = if (builtinResource != null)
                this.json.decodeFromStream(JsonObject.serializer(), builtinResource)
            else
                this.defaultLocalizationContents

            val existsLocalizationContents = this.json.decodeFromStream(
                JsonObject.serializer(),
                FileInputStream(file)
            )

            val securedContents = this.ensureAllExists(
                defaultContents,
                existsLocalizationContents
            )

            this.json.encodeToStream(
                JsonObject.serializer(),
                securedContents,
                FileOutputStream(file)
            )

            this.loadedLocalizationContents[file.nameWithoutExtension] = securedContents
        }
        this.fallbackContents = this.loadedLocalizationContents[
            CandyEconomyPlugin.configuration.fallbackLocale
        ] ?: this.defaultLocalizationContents
    }

    fun has(locale: Locale, key: String): Boolean {
        return this.loadedLocalizationContents.any { it.key == locale.toStringTag() && it.value.containsKey(key) } ||
                this.fallbackContents.containsKey(key)
    }

    fun localize(locale: Locale?, key: String, default: String? = null): String {
        if (locale == null)
            return this.fallbackContents[key]?.jsonPrimitive?.content ?: default ?: key
        if (!has(locale, key))
            return default ?: key
        return (this.loadedLocalizationContents[locale.toStringTag()]?.get(key) ?: this.fallbackContents[key])
            ?.jsonPrimitive?.content ?: default ?: key
    }

    private fun ensureAllExists(baseObject: JsonObject, fixObject: JsonObject): JsonObject {
        val contents = fixObject.toMutableMap()
        for ((key, value) in baseObject) {
            if (!contents.containsKey(key)) {
                contents[key] = value
            }
        }
        return JsonObject(contents)
    }

}