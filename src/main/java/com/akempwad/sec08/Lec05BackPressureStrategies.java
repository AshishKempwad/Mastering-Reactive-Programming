package com.akempwad.sec08;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

import java.time.Duration;

public class Lec05BackPressureStrategies {

    private static final Logger log = LoggerFactory.getLogger(Lec05BackPressureStrategies.class);

    public static void main(String[] args) {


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
              //  .onBackpressureBuffer()    //Nice for occasional burst of data
             //   .onBackpressureError()     //Throws error to sub and stop pub from generating data
             //   .onBackpressureBuffer(10)   //Till 10 items received it is handled post that it throws error
             //   .onBackpressureDrop() //Only requested items are received , rest are dropped
                .onBackpressureLatest()
                .log()
                .limitRate(1)
                .publishOn(Schedulers.boundedElastic())
                .map(m -> timeConsumingTask(m))
                .subscribe();

        Util.sleepSeconds(60);
    }


    private static int timeConsumingTask(int i) {
        log.info("Receiving {}", i);
        Util.sleepSeconds(1);
        return i;
    }
}
