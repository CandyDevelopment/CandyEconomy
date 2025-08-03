package net.deechael.candyeconomy.scheduler

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Runnable
import net.deechael.candyeconomy.plugin.CandyEconomyPaperPlugin
import org.bukkit.Bukkit
import kotlin.coroutines.CoroutineContext

object BukkitAsyncScheduler : CoroutineDispatcher() {

    override fun dispatch(context: CoroutineContext, block: Runnable) {
        Bukkit.getScheduler().runTaskAsynchronously(CandyEconomyPaperPlugin, block)
    }

}