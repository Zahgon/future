package io.trane.future;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;
import java.util.function.Supplier;
import org.openjdk.jmh.annotations.Benchmark;

public class JavaSyncFutureBenchmark {

    private static final String string = "s";

    private static final RuntimeException exception = new RuntimeException();

    private static final Supplier<String> exceptionSupplier = () -> {
        throw exception;
    };

    private static final CompletableFuture<String> constFuture = CompletableFuture.completedFuture(string);

    private static final CompletableFuture<Void> constVoidFuture = CompletableFuture.completedFuture(null);

    private static final Function<String, String> mapF = i -> string;

    private static final Function<String, CompletableFuture<String>> flatMapF = i -> constFuture;

    private static final Runnable ensureF = () -> {
    };

    @Benchmark
    public CompletableFuture<String> newPromise() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public CompletableFuture<String> value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public CompletableFuture<String> exception() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapConst() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapConstN() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapPromise() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapPromiseN() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapConst() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapConstN() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapPromise() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapPromiseN() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensureConst() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensureConstN() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensurePromise() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensurePromiseN() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String setValue() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String setValueN() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private CompletableFuture<Integer> loop(int i) {
        if (i > 0)
            if (i % 512 == 0)
                return CompletableFuture.completedFuture(i - 1).thenComposeAsync(this::loop);
            else
                return CompletableFuture.completedFuture(i - 1).thenCompose(this::loop);
        else
            return CompletableFuture.completedFuture(0);
    }

    @Benchmark
    public Integer recursiveConst() throws InterruptedException, ExecutionException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
