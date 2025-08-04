@file:Suppress("UNCHECKED_CAST")

package net.deechael.candyeconomy.scheduler

import kotlinx.coroutines.*
import kotlinx.coroutines.channels.Channel
import kotlin.coroutines.ContinuationInterceptor
import kotlin.coroutines.CoroutineContext
import kotlin.coroutines.coroutineContext

private typealias SuspendAction<T> = suspend () -> T

private class QueuedTask(
    val action: SuspendAction<Any?>,
    val resultReceiver: CompletableDeferred<Any?>,
)

private object QueuedContextMarker : CoroutineContext.Element, CoroutineContext.Key<QueuedContextMarker> {
    override val key: CoroutineContext.Key<QueuedContextMarker> = this
}

class QueuedScheduler(
    coroutineScope: CoroutineScope = CoroutineScope(Dispatchers.BukkitMain),
    coroutineContext: CoroutineContext = coroutineScope.coroutineContext
) {

    @Volatile
    private var _isActive = true
    val isActive: Boolean
        get() = _isActive


    private val lifecycleScope = createLifecycleScope(coroutineScope, coroutineContext)
    private val confinementContext = coroutineContext.createSingleParallelismContext() + QueuedContextMarker
    private val channel = Channel<QueuedTask>(Channel.UNLIMITED)

    init {
        lifecycleScope.launch(confinementContext) {
            for (task in channel) {
                executeTask(task)
            }
        }
    }

    suspend fun <T> execute(action: SuspendAction<T>): T {
        check(isActive) { "This ConfinementExecutor instance is not active" }
        if (coroutineContext.isQueuedContext) {
            return action()
        }
        val resultReceiver = CompletableDeferred<Any?>()
        channel.send(QueuedTask(action, resultReceiver))
        return resultReceiver.await() as T
    }

    fun <T> executeAsync(action: SuspendAction<T>): Deferred<T> {
        check(isActive) { "This ConfinementExecutor instance is not active" }
        return lifecycleScope.async { execute(action) }
    }

    fun cancel() {
        if (!isActive) return
        channel.cancel()
        lifecycleScope.coroutineContext[Job]?.cancel()
        _isActive = false
    }

    suspend fun cancelAndJoin() {
        if (!isActive) return
        withContext(NonCancellable) {
            channel.cancel()
            lifecycleScope.coroutineContext[Job]?.cancelAndJoin()
            this@QueuedScheduler._isActive = false
        }
    }

    private suspend fun executeTask(task: QueuedTask) {
        try {
            task.resultReceiver.complete(task.action())
        } catch (e: CancellationException) {
            task.resultReceiver.cancel(e)
            throw e
        } catch (e: Throwable) {
            task.resultReceiver.completeExceptionally(e)
        }
    }

    private fun createLifecycleScope(
        parentScope: CoroutineScope,
        parentContext: CoroutineContext
    ): CoroutineScope {
        return CoroutineScope(parentContext + SupervisorJob(findParentJob(parentScope, parentContext)))
    }

    private fun findParentJob(coroutineScope: CoroutineScope, coroutineContext: CoroutineContext): Job {
        return coroutineContext[Job] ?: coroutineScope.coroutineContext[Job] ?: error("Unable to find a parent job")
    }

    private fun CoroutineContext.createSingleParallelismContext(): CoroutineContext {
        val dispatcher = this[ContinuationInterceptor] as? CoroutineDispatcher ?: Dispatchers.Main
        return dispatcher.limitedParallelism(1)
    }

    private val CoroutineContext.isQueuedContext: Boolean
        get() = this[QueuedContextMarker] != null

}

fun CoroutineScope.createQueuedScheduler(coroutineContext: CoroutineContext = this.coroutineContext): QueuedScheduler {
    return QueuedScheduler(this, coroutineContext)
}