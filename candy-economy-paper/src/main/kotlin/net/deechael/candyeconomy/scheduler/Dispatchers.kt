package net.deechael.candyeconomy.scheduler

import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers


val Dispatchers.BukkitMain: CoroutineDispatcher
    get() = BukkitMainScheduler

val Dispatchers.BukkitAsync: CoroutineDispatcher
    get() = BukkitAsyncScheduler

val Dispatchers.Async: CoroutineDispatcher
    get() = AsyncScheduler

val Dispatchers.GlobalRegion: CoroutineDispatcher
    get() = GlobalRegionScheduler