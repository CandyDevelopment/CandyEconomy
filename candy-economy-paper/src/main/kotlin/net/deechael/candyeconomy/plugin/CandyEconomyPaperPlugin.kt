package net.deechael.candyeconomy.plugin

import com.github.shynixn.mccoroutine.bukkit.SuspendingJavaPlugin
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import net.deechael.candyeconomy.configuration.CandyEconomyConfiguration
import net.deechael.candyeconomy.configuration.CandyEconomyConfigurationLoader
import net.deechael.candyeconomy.scheduler.BukkitAsync
import net.deechael.candyeconomy.scheduler.BukkitMain
import net.deechael.candyeconomy.support.serviceio.ServiceIOEconomy
import net.deechael.candyeconomy.support.vault.VaultEconomySupport
import net.deechael.candyeconomy.support.vault2.Vault2EconomySupport
import org.bukkit.Bukkit

object CandyEconomyPaperPlugin : SuspendingJavaPlugin() {

    val scope = CoroutineScope(Dispatchers.Default)

    private lateinit var configurationLoader: CandyEconomyConfigurationLoader
    val configuration: CandyEconomyConfiguration
        get() = this.configurationLoader.get()

    override fun onEnable() {
        this.configurationLoader = CandyEconomyConfigurationLoader(this.dataFolder)
        this.configurationLoader.reload()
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