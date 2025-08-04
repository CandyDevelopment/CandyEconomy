package net.deechael.candyeconomy.plugin

import com.github.shynixn.mccoroutine.bukkit.SuspendingJavaPlugin

object CandyEconomyPaperPlugin : SuspendingJavaPlugin() {

    override fun onEnable() {
        CandyEconomyPlugin.enable()
    }

    override fun onDisable() {
        CandyEconomyPlugin.disable()
    }

}