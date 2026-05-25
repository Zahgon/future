package io.trane.future;

import java.time.Duration;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

final class ExceptionFuture<T> implements SatisfiedFuture<T> {

    private static final Logger logger = Logger.getLogger(ExceptionFuture.class.getName());

    private final Throwable ex;

    protected ExceptionFuture(final Throwable ex) {
        NonFatalException.verify(ex);
        this.ex = ex;
    }

    @Override
    public final <R> Future<R> map(final Function<? super T, ? extends R> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final <R> Future<R> flatMap(final Function<? super T, ? extends Future<R>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> Future<R> transform(final Transformer<? super T, ? extends R> t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> Future<R> transformWith(final Transformer<? super T, ? extends Future<R>> t) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U, R> Future<R> biMap(final Future<U> other, final BiFunction<? super T, ? super U, ? extends R> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <U, R> Future<R> biFlatMap(final Future<U> other, final BiFunction<? super T, ? super U, ? extends Future<R>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Future<T> onSuccess(final Consumer<? super T> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Future<T> onFailure(final Consumer<Throwable> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Future<T> respond(final Responder<? super T> r) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Future<T> rescue(final Function<Throwable, ? extends Future<T>> f) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final Future<Void> voided() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final T get(final Duration timeout) throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final boolean equals(final Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
