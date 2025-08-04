package net.deechael.candyeconomy.scheduler

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Runnable
import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import org.bukkit.Bukkit
import kotlin.coroutines.CoroutineContext

object GlobalRegionScheduler : CoroutineDispatcher() {

    override fun dispatch(context: CoroutineContext, block: Runnable) {
        Bukkit.getGlobalRegionScheduler().run(CandyEconomyPlugin.plugin) { block.run() }
    }

}