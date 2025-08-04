package net.deechael.candyeconomy.scheduler

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Runnable
import net.deechael.candyeconomy.plugin.CandyEconomyPlugin
import org.bukkit.Bukkit
import kotlin.coroutines.CoroutineContext

object AsyncScheduler : CoroutineDispatcher() {

    override fun dispatch(context: CoroutineContext, block: Runnable) {
        Bukkit.getAsyncScheduler().runNow(CandyEconomyPlugin.plugin) { block.run() }
    }

}