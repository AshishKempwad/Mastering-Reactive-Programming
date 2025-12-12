package com.akempwad.sec08;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

public class Lec02LimitRate {

    private static final Logger log = LoggerFactory.getLogger(Lec02LimitRate.class);

    public static void main(String[] args) {

        var producer = Flux.generate(() -> 1,
                        (state, sink) -> {
                            log.info("generating {} ", state);
                            sink.next(state);
                            return ++state;
                        }

                ).cast(Integer.class)
                .subscribeOn(Schedulers.parallel());

        producer
                .limitRate(5)    ///Producer produces only limited items at and waits for sub to consume before generating further
                .publishOn(Schedulers.boundedElastic())
                .map(m -> timeConsumingTask(m))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(60);
    }


    private static int timeConsumingTask(int i) {
        Util.sleepSeconds(1);
        return i;
    }
}
