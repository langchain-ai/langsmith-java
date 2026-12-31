package com.langchain.smith.core

import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit.MILLISECONDS
import java.util.concurrent.TimeUnit.SECONDS
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.condition.EnabledForJreRange
import org.junit.jupiter.api.condition.JRE

internal class PhantomReachableTest {

    @Test
    fun closeWhenPhantomReachable_whenObservedIsGarbageCollected_closesCloseable() {
        var closed = false
        val closeable = AutoCloseable { closed = true }

        closeWhenPhantomReachable(
            // Pass an inline object for the object to observe so that it becomes immediately
            // unreachable.
            Any(),
            closeable,
        )

        assertThat(closed).isFalse()

        System.gc()
        Thread.sleep(100)

        assertThat(closed).isTrue()
    }

    @Test
    @EnabledForJreRange(min = JRE.JAVA_9)
    fun garbageCollectingWrapperShutsDownExecutor() {
        val delegate = Executors.newSingleThreadExecutor()
        try {
            // Keep the delegate reachable while allowing the wrapper to be collected.
            PhantomReachableExecutorService(delegate)

            val start = System.nanoTime()
            while (!delegate.isShutdown && System.nanoTime() - start < SECONDS.toNanos(5)) {
                System.gc()
                delegate.awaitTermination(20, MILLISECONDS)
            }

            assertThat(delegate.isShutdown).isTrue()
        } finally {
            delegate.shutdownNow()
        }
    }
}
