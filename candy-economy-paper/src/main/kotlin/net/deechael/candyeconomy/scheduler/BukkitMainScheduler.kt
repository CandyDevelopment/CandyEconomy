package net.deechael.candyeconomy.scheduler

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Runnable
import net.deechael.candyeconomy.plugin.CandyEconomyPaperPlugin
import org.bukkit.Bukkit
import kotlin.coroutines.CoroutineContext

object BukkitMainScheduler : CoroutineDispatcher() {

    override fun dispatch(context: CoroutineContext, block: Runnable) {
        Bukkit.getScheduler().runTask(CandyEconomyPaperPlugin, block)
    }

}