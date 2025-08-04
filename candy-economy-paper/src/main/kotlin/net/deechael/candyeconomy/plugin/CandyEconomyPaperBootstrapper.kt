@file:Suppress("UnstableApiUsage")

package net.deechael.candyeconomy.plugin

import io.papermc.paper.plugin.bootstrap.BootstrapContext
import io.papermc.paper.plugin.bootstrap.PluginBootstrap
import io.papermc.paper.plugin.bootstrap.PluginProviderContext
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents
import org.bukkit.plugin.java.JavaPlugin

class CandyEconomyPaperBootstrapper : PluginBootstrap {

    override fun bootstrap(context: BootstrapContext) {
        try {
            // 1.20.5+
            context.lifecycleManager.registerEventHandler(LifecycleEvents.COMMANDS) { event ->
            }
        } catch (e: NoSuchFieldError) {
            // 1.19-1.20.4
        }
    }

    override fun createPlugin(context: PluginProviderContext): JavaPlugin {
        return CandyEconomyPaperPlugin
    }

}