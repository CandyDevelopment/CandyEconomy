package net.deechael.candyeconomy.support.vault2

import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import net.deechael.candyeconomy.support.candy.CandyEconomySupport
import net.milkbowl.vault2.economy.AccountPermission
import net.milkbowl.vault2.economy.Economy
import net.milkbowl.vault2.economy.EconomyResponse
import org.bukkit.Bukkit
import org.bukkit.plugin.ServicePriority
import java.math.BigDecimal
import java.util.*

object Vault2EconomySupport : Economy {

    fun inject() {
        Bukkit.getServicesManager()
            .register(Economy::class.java, this, CandyEconomyPlugin.plugin, ServicePriority.Highest)
    }

    override fun isEnabled(): Boolean {
        return true
    }

    override fun getName(): String {
        return CandyEconomySupport.getName()
    }

    override fun hasSharedAccountSupport(): Boolean {
        return CandyEconomySupport.supportBank()
    }

    override fun hasMultiCurrencySupport(): Boolean {
        return CandyEconomySupport.supportMulticurrency()
    }

    override fun fractionalDigits(pluginName: String): Int {
        return CandyEconomySupport.fractionalDigits()
    }

    @Deprecated("Deprecated in Java")
    override fun format(amount: BigDecimal): String {
        return CandyEconomySupport.formatDefault(amount)
    }

    override fun format(pluginName: String, amount: BigDecimal): String {
        return CandyEconomySupport.formatDefault(amount)
    }

    @Deprecated("Deprecated in Java")
    override fun format(amount: BigDecimal, currency: String): String {
        return CandyEconomySupport.formatCurrency(currency, amount)
    }

    override fun format(
        pluginName: String,
        amount: BigDecimal,
        currency: String
    ): String {
        return CandyEconomySupport.formatCurrency(currency, amount)
    }

    override fun hasCurrency(currency: String): Boolean {
        return CandyEconomySupport.hasCurrency(currency)
    }

    override fun getDefaultCurrency(pluginName: String): String {
        return CandyEconomySupport.getDefaultCurrencyId()
    }

    override fun defaultCurrencyNamePlural(pluginName: String): String {
        return CandyEconomySupport.getDefaultCurrencyNamePlural(null)
    }

    override fun defaultCurrencyNameSingular(pluginName: String): String {
        return CandyEconomySupport.getDefaultCurrencyNameSingular(null)
    }

    override fun currencies(): Collection<String> {
        return CandyEconomyPlugin.configuration
            .extraCurrency
            .map { it.id }
            .toMutableList()
            .apply {
                this.add(CandyEconomyPlugin.configuration.defaultCurrencyId)
            }
            .toList()
    }

    @Deprecated("Deprecated in Java")
    override fun createAccount(accountID: UUID, name: String): Boolean {
        TODO("Not yet implemented")
    }

    override fun createAccount(accountID: UUID, name: String, player: Boolean): Boolean {
        TODO("Not yet implemented")
    }

    @Deprecated("Deprecated in Java")
    override fun createAccount(
        accountID: UUID,
        name: String,
        worldName: String
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun createAccount(
        accountID: UUID,
        name: String,
        worldName: String,
        player: Boolean
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun getUUIDNameMap(): Map<UUID, String> {
        TODO("Not yet implemented")
    }

    override fun getAccountName(accountID: UUID): Optional<String?>? {
        TODO("Not yet implemented")
    }

    override fun hasAccount(accountID: UUID): Boolean {
        return CandyEconomySupport.hasAccount(accountID)
    }

    override fun hasAccount(accountID: UUID, worldName: String): Boolean {
        return this.hasAccount(accountID)
    }

    override fun renameAccount(accountID: UUID, name: String): Boolean {
        TODO("Not yet implemented")
    }

    override fun renameAccount(plugin: String, accountID: UUID, name: String): Boolean {
        TODO("Not yet implemented")
    }

    override fun deleteAccount(plugin: String, accountID: UUID): Boolean {
        TODO("Not yet implemented")
    }

    override fun accountSupportsCurrency(
        plugin: String,
        accountID: UUID,
        currency: String
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun accountSupportsCurrency(
        plugin: String,
        accountID: UUID,
        currency: String,
        world: String
    ): Boolean {
        TODO("Not yet implemented")
    }

    @Deprecated("Deprecated in Java")
    override fun getBalance(pluginName: String, accountID: UUID): BigDecimal {
        TODO("Not yet implemented")
    }

    @Deprecated("Deprecated in Java")
    override fun getBalance(
        pluginName: String,
        accountID: UUID,
        world: String
    ): BigDecimal {
        TODO("Not yet implemented")
    }

    @Deprecated("Deprecated in Java")
    override fun getBalance(
        pluginName: String,
        accountID: UUID,
        world: String,
        currency: String
    ): BigDecimal {
        TODO("Not yet implemented")
    }

    override fun has(
        pluginName: String,
        accountID: UUID,
        amount: BigDecimal
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun has(
        pluginName: String,
        accountID: UUID,
        worldName: String,
        amount: BigDecimal
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun has(
        pluginName: String,
        accountID: UUID,
        worldName: String,
        currency: String,
        amount: BigDecimal
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun withdraw(
        pluginName: String,
        accountID: UUID,
        amount: BigDecimal
    ): EconomyResponse {
        TODO("Not yet implemented")
    }

    override fun withdraw(
        pluginName: String,
        accountID: UUID,
        worldName: String,
        amount: BigDecimal
    ): EconomyResponse {
        TODO("Not yet implemented")
    }

    override fun withdraw(
        pluginName: String,
        accountID: UUID,
        worldName: String,
        currency: String,
        amount: BigDecimal
    ): EconomyResponse {
        TODO("Not yet implemented")
    }

    override fun deposit(
        pluginName: String,
        accountID: UUID,
        amount: BigDecimal
    ): EconomyResponse {
        TODO("Not yet implemented")
    }

    override fun deposit(
        pluginName: String,
        accountID: UUID,
        worldName: String,
        amount: BigDecimal
    ): EconomyResponse {
        TODO("Not yet implemented")
    }

    override fun deposit(
        pluginName: String,
        accountID: UUID,
        worldName: String,
        currency: String,
        amount: BigDecimal
    ): EconomyResponse {
        TODO("Not yet implemented")
    }

    override fun createSharedAccount(
        pluginName: String,
        accountID: UUID,
        name: String,
        owner: UUID
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun isAccountOwner(
        pluginName: String,
        accountID: UUID,
        uuid: UUID
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun setOwner(pluginName: String, accountID: UUID, uuid: UUID): Boolean {
        TODO("Not yet implemented")
    }

    override fun isAccountMember(
        pluginName: String,
        accountID: UUID,
        uuid: UUID
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun addAccountMember(
        pluginName: String,
        accountID: UUID,
        uuid: UUID
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun addAccountMember(
        pluginName: String,
        accountID: UUID,
        uuid: UUID,
        vararg initialPermissions: AccountPermission
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun removeAccountMember(
        pluginName: String,
        accountID: UUID,
        uuid: UUID
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun hasAccountPermission(
        pluginName: String,
        accountID: UUID,
        uuid: UUID,
        permission: AccountPermission
    ): Boolean {
        TODO("Not yet implemented")
    }

    override fun updateAccountPermission(
        pluginName: String,
        accountID: UUID,
        uuid: UUID,
        permission: AccountPermission,
        value: Boolean
    ): Boolean {
        TODO("Not yet implemented")
    }
}