package com.akempwad.sec08;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;

public class Lec04FluxCreate {

    private static final Logger log = LoggerFactory.getLogger(Lec04FluxCreate.class);

    /*We don't get built in backpressure handling with create the way we get in generate.
    We have to handle it ourselves.
    Here producer can produce 1 item every 50 ms, but consumer needs 1 sec to consume.
    Create doesn't handle it like generate, it just keeps producing and consumer goes
    for a toss and waits till producer has produced everything, after consuming few items(size of queue - bufferSize.small).

    * */
    public static void main(String[] args) {

        System.setProperty("reactor.bufferSize.small", "20");
        var producer = Flux.create(sink -> {
                    for (int i = 1; i < 500; i++) {
                        log.info("generating {}", i);
                        sink.next(i);
                        Util.sleep(Duration.ofMillis(50));
                    }
                    sink.complete();
                }).cast(Integer.class)
                .subscribeOn(Schedulers.parallel());

        producer
                .publishOn(Schedulers.boundedElastic())
                .map(m -> timeConsumingTask(m))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(60);
    }


    private static int timeConsumingTask(int i) {
        log.info("Receiving {}", i);
        Util.sleepSeconds(1);
        return i;
    }
}
