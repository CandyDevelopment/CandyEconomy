package net.deechael.candyeconomy.configuration

import kotlinx.serialization.encodeToString
import net.peanuuutz.tomlkt.Toml
import net.peanuuutz.tomlkt.decodeFromString
import java.io.File

class CandyEconomyConfigurationLoader(baseDirectory: File) {

    private val toml: Toml = Toml {
        ignoreUnknownKeys = true
    }

    private val configurationFile = File(baseDirectory, "config.toml")

    private var configuration: CandyEconomyConfiguration? = null

    init {
        if (!baseDirectory.isDirectory()) {
            baseDirectory.mkdirs()
        }
        if (!this.configurationFile.isFile) {
            with(this.configurationFile.bufferedWriter(Charsets.UTF_8)) {
                this.write(toml.encodeToString(CandyEconomyConfiguration()))
                this.close()
            }
        }
    }

    fun reload(): CandyEconomyConfiguration {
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