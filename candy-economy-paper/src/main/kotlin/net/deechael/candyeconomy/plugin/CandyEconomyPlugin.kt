package net.deechael.candyeconomy.plugin

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import net.deechael.candyeconomy.configuration.CandyEconomyConfiguration
import net.deechael.candyeconomy.configuration.CandyEconomyConfigurationLoader
import net.deechael.candyeconomy.database.CandyEconomyDatabaseManager
import net.deechael.candyeconomy.scheduler.BukkitAsync
import net.deechael.candyeconomy.scheduler.BukkitMain
import net.deechael.candyeconomy.scheduler.QueuedScheduler
import net.deechael.candyeconomy.support.serviceio.ServiceIOEconomy
import net.deechael.candyeconomy.support.vault.VaultEconomySupport
import net.deechael.candyeconomy.support.vault2.Vault2EconomySupport
import org.bukkit.Bukkit
import org.bukkit.plugin.Plugin
import java.io.File

object CandyEconomyPlugin {

    val plugin: Plugin
        get() = Bukkit.getPluginManager().getPlugin("CandyEconomy")!!
    val dataFolder: File
        get() = CandyEconomyPaperPlugin.dataFolder
    val scope = CoroutineScope(Dispatchers.BukkitMain)
    val queuedScheduler = QueuedScheduler(this.scope, Dispatchers.BukkitMain)

    val configuration: CandyEconomyConfiguration
        get() = CandyEconomyConfigurationLoader.get()

    fun enable() {
        CandyEconomyConfigurationLoader.reload()
        CandyEconomyDatabaseManager.enable()

        if (Bukkit.getPluginManager().isPluginEnabled("Vault")) {
            VaultEconomySupport.inject()
            try {
                Class.forName("net.milkbowl.vault2.economy.Economy")
                Vault2EconomySupport.inject()
            } catch (_: ClassNotFoundException) {
            }
        }
        if (Bukkit.getPluginManager().isPluginEnabled("ServiceIO")) {
            ServiceIOEconomy.inject()
        }
    }

    fun disable() {
        CandyEconomyDatabaseManager.enable()
    }

    fun <T> runTask(task: suspend () -> T): Deferred<T> {
        return this.scope.async(Dispatchers.BukkitMain) {
            return@async task()
        }
    }

    fun <T> runAsyncTask(task: suspend () -> T): Deferred<T> {
        return this.scope.async(Dispatchers.BukkitAsync) {
            return@async task()
        }
    }

}