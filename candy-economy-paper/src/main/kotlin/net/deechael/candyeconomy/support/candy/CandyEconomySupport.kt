package net.deechael.candyeconomy.support.candy

import net.deechael.candyeconomy.database.CandyEconomyDatabaseManager
import net.deechael.candyeconomy.localization.CandyEconomyLocalizationManager
import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import net.kyori.adventure.text.minimessage.MiniMessage
import net.kyori.adventure.text.minimessage.tag.resolver.Formatter
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
import org.bukkit.plugin.Plugin
import java.math.BigDecimal
import java.util.*

object CandyEconomySupport {

    private val formatMiniMessage = MiniMessage.miniMessage()

    fun getPlugin(): Plugin {
        return CandyEconomyPlugin.plugin
    }

    fun getName(): String {
        return "candy_economy"
    }

    fun supportBank(): Boolean {
        return CandyEconomyPlugin.configuration.features.bank
    }

    fun supportMulticurrency(): Boolean {
        return CandyEconomyPlugin.configuration.features.multiCurrency
    }

    fun getDefaultCurrencyId(): String {
        return CandyEconomyPlugin.configuration.defaultCurrencyId
    }

    fun getDefaultCurrencyNamePlural(locale: Locale?): String {
        return CandyEconomyLocalizationManager.localize(
            locale,
            CandyEconomyPlugin.configuration.defaultCurrencyNamePlural
        )
    }

    fun getDefaultCurrencyNameSingular(locale: Locale?): String {
        return CandyEconomyLocalizationManager.localize(
            locale,
            CandyEconomyPlugin.configuration.defaultCurrencyNameSingular
        )
    }

    fun getDefaultCurrencyIcon(): String {
        return CandyEconomyPlugin.configuration.defaultCurrencyIcon
    }

    fun fractionalDigits(): Int {
        return 10
    }

    fun formatDefault(value: BigDecimal): String {
        return PlainTextComponentSerializer.plainText()
            .serialize(
                this.formatMiniMessage.deserialize(
                    CandyEconomyPlugin.configuration.currencyFormat,
                    Formatter.number("value", value),
                    Placeholder.parsed(
                        "currency_name",
                        CandyEconomyLocalizationManager.localize(
                            null,
                            CandyEconomyPlugin.configuration.defaultCurrencyNamePlural
                        )
                    )
                )
            )
    }

    fun formatCurrency(currencyId: String, value: BigDecimal): String {
        val currency = CandyEconomyPlugin.configuration.extraCurrency.find { it.id == currencyId }
        return PlainTextComponentSerializer.plainText()
            .serialize(
                this.formatMiniMessage.deserialize(
                    CandyEconomyPlugin.configuration.currencyFormat,
                    Formatter.number("value", value),
                    Placeholder.parsed(
                        "currency_name",
                        if (currency != null)
                            CandyEconomyLocalizationManager.localize(
                                null,
                                currency.namePlural
                            )
                        else
                            currencyId
                    )
                )
            )
    }

    fun hasCurrency(currencyId: String): Boolean {
        return CandyEconomyPlugin.configuration.extraCurrency.any { it.id == currencyId }
    }

    fun hasAccount(uuid: UUID): Boolean {
        return CandyEconomyDatabaseManager.databaseProvider.findAccount(uuid) != null
    }

    fun getUUIDNameMap(): Map<UUID, String> {
        return CandyEconomyDatabaseManager.databaseProvider.listAccountUuidAndNames()
    }

}