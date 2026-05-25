package io.trane.future;

import org.openjdk.jmh.annotations.Benchmark;
import com.twitter.util.Await;
import com.twitter.util.Future;
import com.twitter.util.Promise;
import scala.Function0;
import scala.Function1;
import scala.runtime.BoxedUnit;

public class TwitterFutureBenchmark {

    private static final String string = "s";

    private static final RuntimeException exception = new RuntimeException();

    private static final Future<String> constFuture = Future.value(string);

    private static final Future<Void> constVoidFuture = Future.Void();

    private static final Function1<String, String> mapF = i -> string;

    private static final Function1<String, Future<String>> flatMapF = i -> constFuture;

    private static final Function0<BoxedUnit> ensureF = () -> BoxedUnit.UNIT;

    @Benchmark
    public Promise<String> newPromise() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Future<String> value() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Benchmark
    public Future<Object> exception() {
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
            return Future.value(i - 1).flatMap(this::loop);
        else
            return Future.value(0);
    }

    @Benchmark
    public Integer recursiveConst() throws Exception {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
