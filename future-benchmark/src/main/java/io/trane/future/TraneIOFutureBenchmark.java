package io.trane.future;

import java.time.Duration;
import java.util.function.Function;
import org.openjdk.jmh.annotations.Benchmark;

public class TraneIOFutureBenchmark {

    private static final String string = "s";

    private static final RuntimeException exception = new RuntimeException();

    private static final Future<String> constFuture = Future.value(string);

    private static final Future<Void> constVoidFuture = Future.VOID;

    private static final Function<String, String> mapF = i -> string;

    private static final Function<String, Future<String>> flatMapF = i -> constFuture;

    private static final Runnable ensureF = () -> {
    };

    @Benchmark
    public Promise<String> newPromise() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Future<String> value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Future<String> exception() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapConst() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapConstN() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapPromise() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapPromiseN() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapConst() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapConstN() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapPromise() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapPromiseN() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensureConst() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensureConstN() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensurePromise() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensurePromiseN() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String setValue() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String setValueN() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Future<Integer> loop(int i) {
        return Tailrec.apply(() -> {
            if (i > 0)
                return Future.value(i - 1).flatMap(this::loop);
            else
                return Future.value(0);
        });
    }

    @Benchmark
    public Integer recursiveConst() throws CheckedFutureException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
