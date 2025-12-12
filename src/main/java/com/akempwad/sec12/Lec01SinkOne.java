package com.akempwad.sec12;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Sinks;

public class Lec01SinkOne {

    private static final Logger log = LoggerFactory.getLogger(Lec01SinkOne.class);
    public static void main(String[] args) {
      //  demo1();
      //  demo2();
        demo3();
    }

    private static void demo1(){
        var sink = Sinks.one();    //Sink acts like both pub and sub
        var mono = sink.asMono();

        sink.tryEmitValue("hi");
        mono.subscribe(Util.subscriber());
    }


    //We can have multiple subscribers
    private static void demo2(){
        var sink = Sinks.one();
        var mono = sink.asMono();

        mono.subscribe(Util.subscriber("sam"));
        mono.subscribe(Util.subscriber("mike"));
        sink.tryEmitValue("hi");
    }

    private static void demo3(){
        var sink = Sinks.one();
        var mono = sink.asMono();

        mono.subscribe(Util.subscriber("sam"));
        //Emit value has 2 parameters -
        // 1) message and
        // 2) can have a lambda that takes signalType and emitResult and return a boolean value

        sink.emitValue("hi",((signalType, emitResult) -> {
            log.info("hi");
            log.info(signalType.name());
            log.info(emitResult.name());

            return false;
        }));

        sink.emitValue("hello",((signalType, emitResult) -> {
            log.info("hello");
            log.info(signalType.name());
            log.info(emitResult.name());

            return false;
        }));
    }
}
