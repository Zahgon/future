package io.trane.future;

interface WaitQueue<T> {

    WaitQueue<T> add(Continuation<T, ?> c);

    void flush(Future<T> result);

    void forward(Promise<T> target);
}

final class WaitQueueHeadTail<T> implements WaitQueue<T> {

    private final Continuation<T, ?> head;

    private final WaitQueue<T> tail;

    WaitQueueHeadTail(final Continuation<T, ?> head, final WaitQueue<T> tail) {
        this.head = head;
        this.tail = tail;
    }

    @Override
    public final WaitQueue<T> add(final Continuation<T, ?> c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public final void flush(final Future<T> result) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    @Override
    public final void forward(final Promise<T> target) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
