package io.trane.future;

import org.openjdk.jmh.annotations.Benchmark;
import scala.Function1;
import scala.concurrent.Await;
import scala.concurrent.ExecutionContext;
import scala.concurrent.Future;
import scala.concurrent.Future$;
import scala.concurrent.Promise;
import scala.concurrent.duration.Duration;
import scala.concurrent.duration.Duration.Infinite;
import scala.util.Try;

public class ScalaFutureBenchmark {

    private static final String string = "s";

    private static final RuntimeException exception = new RuntimeException();

    private static final ExecutionContext ec = scala.concurrent.ExecutionContext.global();

    private static final Future<String> constFuture = Future.successful(string);

    private static final Future<Void> constVoidFuture = Future.successful(null);

    private static final Function1<String, String> mapF = i -> string;

    private static final Function1<String, Future<String>> flatMapF = i -> constFuture;

    private static final Function1<Try<Void>, Try<Void>> ensureF = t -> t;

    private static final Infinite inf = Duration.Inf();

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
    public String mapConst() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapConstN() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapPromise() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String mapPromiseN() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapConst() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapConstN() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapPromise() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String flatMapPromiseN() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensureConst() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensureConstN() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensurePromise() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Void ensurePromiseN() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String setValue() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public String setValueN() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Future<Integer> loop(int i) {
        if (i > 0)
            return Future.successful(i - 1).flatMap(this::loop, ec);
        else
            return Future.successful(0);
    }

    @Benchmark
    public Integer recursiveConst() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
