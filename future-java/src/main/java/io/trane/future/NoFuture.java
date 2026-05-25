package io.trane.future;

import java.time.Duration;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;

class NoFuture<T> implements Future<T> {

    @Override
    public void raise(final Throwable ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> interruptible() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <R> Future<R> map(final Function<? super T, ? extends R> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <R> Future<R> flatMap(final Function<? super T, ? extends Future<R>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <R> Future<R> transform(final Transformer<? super T, ? extends R> t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <R> Future<R> transformWith(final Transformer<? super T, ? extends Future<R>> t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <U, R> Future<R> biMap(final Future<U> other, final BiFunction<? super T, ? super U, ? extends R> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public <U, R> Future<R> biFlatMap(final Future<U> other, final BiFunction<? super T, ? super U, ? extends Future<R>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> ensure(final Runnable r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> onSuccess(final Consumer<? super T> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> onFailure(final Consumer<Throwable> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> respond(final Responder<? super T> r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> rescue(final Function<Throwable, ? extends Future<T>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDefined() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public T get(final Duration timeout) throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void join(final Duration timeout) throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public Future<Void> voided() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> delayed(final Duration delay, final ScheduledExecutorService scheduler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void proxyTo(final Promise<T> p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Future<T> within(final Duration timeout, final ScheduledExecutorService scheduler, final Throwable exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
