package io.trane.future;

import java.time.Duration;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

interface SatisfiedFuture<T> extends Future<T> {

    static final Logger logger = Logger.getLogger(SatisfiedFuture.class.getName());

    @Override
    default Future<T> ensure(final Runnable r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void raise(final Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Future<T> interruptible() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default boolean isDefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void proxyTo(final Promise<T> p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Future<T> delayed(final Duration delay, final ScheduledExecutorService scheduler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default Future<T> within(final Duration timeout, final ScheduledExecutorService scheduler, final Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    default void join(final Duration timeout) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}

final class DelayedSatisfiedFuture<T> extends Promise<T> implements Runnable {

    private final SatisfiedFuture<T> result;

    public DelayedSatisfiedFuture(final SatisfiedFuture<T> result) {
        this.result = result;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
