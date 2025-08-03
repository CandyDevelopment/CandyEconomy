package net.deechael.candyeconomy.support.candy

import net.deechael.candyeconomy.database.CandyEconomyDatabaseManager
import net.deechael.candyeconomy.localization.CandyEconomyLocalizationManager
import net.deechael.candyeconomy.plugin.CandyEconomyPaperPlugin
import org.bukkit.plugin.Plugin
import java.util.Locale
import java.util.UUID

object CandyEconomySupport {

    fun getPlugin(): Plugin {
        return CandyEconomyPaperPlugin
    }

    fun getName(): String {
        return "candy_economy"
    }

    fun supportBank(): Boolean {
        return CandyEconomyPaperPlugin.configuration.features.bank
    }

    fun supportMulticurrency(): Boolean {
        return CandyEconomyPaperPlugin.configuration.features.multiCurrency
    }

    fun getDefaultCurrencyNamePlural(locale: Locale): String {
        return CandyEconomyLocalizationManager.localize(locale, "currency.default.name.plural")
    }

    fun getDefaultCurrencyNameSingular(locale: Locale): String {
        return CandyEconomyLocalizationManager.localize(locale, "currency.default.name.singular")
    }

    fun getDefaultCurrencyIcon(): String {
        return CandyEconomyPaperPlugin.configuration.defaultCurrencyIcon
    }

    fun hasAccount(uuid: UUID): Boolean {
        return CandyEconomyDatabaseManager.databaseProvider.findAccount(uuid) != null
    }

}