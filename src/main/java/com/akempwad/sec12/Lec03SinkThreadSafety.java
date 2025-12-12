package com.akempwad.sec12;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Sinks;

import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

public class Lec03SinkThreadSafety {


    private static final Logger log = LoggerFactory.getLogger(Lec03SinkThreadSafety.class);

    public static void main(String[] args) {
        // demo1();
        demo2();
    }

    //By deafult sinks are not thread safe.
    //In below example we can see that the size of list is not consistently 1000, becuase of multiple threads adding it in parallel.
    //Hence, it is not thread safe.
    private static void demo1() {
        var sink = Sinks.many().unicast().onBackpressureBuffer();
        var flux = sink.asFlux();

        var list = new ArrayList<>();
        flux.subscribe(x -> list.add(x));

        for (int i = 0; i < 1000; i++) {
            var j = i;
            CompletableFuture.runAsync(() -> {
                sink.tryEmitNext(j);
            });
        }

        Util.sleepSeconds(2);

        log.info("list size: {}", list.size());
    }

    //We are making it thread safe by adding emitNext in place of tryEmitNext.
    //EmitNext manually handles the errors during threading
    private static void demo2() {
        var sink = Sinks.many().unicast().onBackpressureBuffer();
        var flux = sink.asFlux();

        var list = new ArrayList<>();
        flux.subscribe(x -> list.add(x));

        for (int i = 0; i < 1000; i++) {
            var j = i;
            CompletableFuture.runAsync(() -> {
                sink.emitNext(j, ((signalType, emitResult) -> {
                    return Sinks.EmitResult.FAIL_NON_SERIALIZED.equals(emitResult);
                }));
            });
        }

        Util.sleepSeconds(2);

        log.info("list size: {}", list.size());
    }
}
