package com.akempwad.sec07;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

public class Lec05PublishOn {
    private static final Logger log = LoggerFactory.getLogger(Lec05PublishOn.class);

    public static void main(String[] args) {
//PublishOn is for downStream and SubscribeOn is for upStream
        //In simple terms, while going up from down(first iteration - subscriber to publisher)
        // we only consider subscribeOn.
        //And publishOn is considered while coming from top to down(publisher to subscriber)
        var flux = Flux.create(sink->{
                    for(int i=1;i<3;i++){
                        log.info("generating {} ",i);
                        sink.next(i);
                    }
                    sink.complete();
                })
                .publishOn(Schedulers.parallel())
                .doOnNext(v->log.info("value : {}",v))
                .doFirst(()->log.info("first1 "))
                .publishOn(Schedulers.boundedElastic())
                .doFirst(()->log.info("first2"));

        Runnable runnable1 = () -> flux.subscribe(Util.subscriber("sub1"));

        Thread.ofPlatform().start(runnable1);

        Util.sleepSeconds(2);
    }
}
