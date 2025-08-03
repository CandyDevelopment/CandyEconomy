package net.deechael.candyeconomy.support.serviceio

import kotlinx.coroutines.future.asCompletableFuture
import net.deechael.candyeconomy.plugin.CandyEconomyPaperPlugin
import net.deechael.candyeconomy.support.candy.CandyEconomySupport
import net.thenextlvl.service.api.economy.Account
import net.thenextlvl.service.api.economy.EconomyController
import org.bukkit.Bukkit
import org.bukkit.World
import org.bukkit.plugin.Plugin
import org.bukkit.plugin.ServicePriority
import org.jetbrains.annotations.Unmodifiable
import java.util.Locale
import java.util.Optional
import java.util.UUID
import java.util.concurrent.CompletableFuture

object ServiceIOEconomy : EconomyController {

    fun inject() {
        Bukkit.getServicesManager().register(EconomyController::class.java, this, CandyEconomyPaperPlugin, ServicePriority.Highest)
    }

    override fun format(p0: Number): String {
        TODO("Not yet implemented")
    }

    override fun fractionalDigits(): Int {
        TODO("Not yet implemented")
    }

    override fun getCurrencyNamePlural(locale: Locale): String {
        TODO("Not yet implemented")
    }

    override fun getCurrencyNameSingular(locale: Locale): String {
        TODO("Not yet implemented")
    }

    override fun getCurrencySymbol(): String {
        return CandyEconomySupport.getDefaultCurrencyIcon()
    }

    override fun loadAccounts(): CompletableFuture<@Unmodifiable Set<Account>> {
        TODO("Not yet implemented")
    }

    override fun getAccounts(): @Unmodifiable Set<Account> {
        TODO("Not yet implemented")
    }

    override fun getAccount(player: UUID): Optional<Account> {
        TODO("Not yet implemented")
    }

    override fun getAccount(
        player: UUID,
        world: World
    ): Optional<Account> {
        TODO("Not yet implemented")
    }

    override fun createAccount(p0: UUID): CompletableFuture<Account> {
        return CandyEconomyPaperPlugin.runAsyncTask {
            ServiceIOAccount()
        }.asCompletableFuture()
    }

    override fun createAccount(
        p0: UUID,
        p1: World
    ): CompletableFuture<Account> {
        TODO("Not yet implemented")
    }

    override fun loadAccount(p0: UUID): CompletableFuture<Optional<Account>> {
        TODO("Not yet implemented")
    }

    override fun loadAccount(
        p0: UUID,
        p1: World
    ): CompletableFuture<Optional<Account>> {
        TODO("Not yet implemented")
    }

    override fun deleteAccount(p0: UUID): CompletableFuture<Boolean> {
        TODO("Not yet implemented")
    }

    override fun deleteAccount(
        p0: UUID,
        p1: World
    ): CompletableFuture<Boolean> {
        TODO("Not yet implemented")
    }

    override fun getPlugin(): Plugin {
        return CandyEconomySupport.getPlugin()
    }

    override fun getName(): String {
        return CandyEconomySupport.getName()
    }

}