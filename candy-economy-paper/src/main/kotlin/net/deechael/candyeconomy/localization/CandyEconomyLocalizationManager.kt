@file:OptIn(ExperimentalSerializationApi::class)

package net.deechael.candyeconomy.localization

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.decodeFromStream
import kotlinx.serialization.json.encodeToStream
import kotlinx.serialization.json.jsonPrimitive
import net.deechael.candyeconomy.dsl.jsonObject
import net.deechael.candyeconomy.extension.toStringTag
import net.deechael.candyeconomy.plugin.CandyEconomyPaperPlugin
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.util.Locale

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
            CandyEconomyPaperPlugin.saveResource("locale/$builtinSupported.json", false)
        }
        val localeFiles = File(CandyEconomyPaperPlugin.dataFolder, "locale").listFiles()
        if (localeFiles == null || localeFiles.isEmpty())
            return
        for (file in localeFiles) {
            val builtinResource = CandyEconomyPaperPlugin.getResource("locale/${file.name}")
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
            CandyEconomyPaperPlugin.configuration.fallbackLocale
        ] ?: this.defaultLocalizationContents
    }

    fun has(locale: Locale, key: String): Boolean {
        return this.loadedLocalizationContents.any { it.key == locale.toStringTag() && it.value.containsKey(key) } ||
                this.fallbackContents.containsKey(key)
    }

    fun localize(locale: Locale, key: String, default: String? = null): String {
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