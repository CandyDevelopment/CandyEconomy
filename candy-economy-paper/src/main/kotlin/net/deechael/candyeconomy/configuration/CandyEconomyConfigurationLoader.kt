package net.deechael.candyeconomy.configuration

import kotlinx.serialization.encodeToString
import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import net.peanuuutz.tomlkt.Toml
import net.peanuuutz.tomlkt.decodeFromString
import java.io.File

object CandyEconomyConfigurationLoader {

    private val toml: Toml = Toml {
        ignoreUnknownKeys = true
    }

    private val configurationFile
        get() = File(CandyEconomyPlugin.dataFolder, "config.toml")

    private var configuration: CandyEconomyConfiguration? = null

    fun reload(): CandyEconomyConfiguration {
        if (!CandyEconomyPlugin.dataFolder.isDirectory) {
            CandyEconomyPlugin.dataFolder.mkdirs()
        }
        if (!this.configurationFile.isFile) {
            with(this.configurationFile.bufferedWriter(Charsets.UTF_8)) {
                this.write(toml.encodeToString(CandyEconomyConfiguration()))
                this.close()
            }
        }
        val configuration = with(this.configurationFile.bufferedReader(Charsets.UTF_8)) {
            toml.decodeFromString<CandyEconomyConfiguration>(this.readText())
        }
        with(this.configurationFile.bufferedWriter(Charsets.UTF_8)) {
            this.write(toml.encodeToString(configuration))
            this.close()
        }
        this.configuration = configuration
        return configuration
    }

    fun get(): CandyEconomyConfiguration {
        if (this.configuration != null)
            return this.configuration!!
        return this.reload()
    }

}