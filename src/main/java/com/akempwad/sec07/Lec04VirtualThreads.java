package com.akempwad.sec07;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.scheduler.Schedulers;

public class Lec04VirtualThreads {


    private static final Logger log = LoggerFactory.getLogger(Lec04VirtualThreads.class);

    public static void main(String[] args) {

        //Virtual threads are not for CPU tasks they are for IO operations
        //In order to use virtual threads, we need to set some property as true

        System.setProperty("reactor.schedulers.defaultBoundedElasticOnVirtualThreads","true");
        var flux = Flux.create(sink->{
                    for(int i=1;i<3;i++){
                        log.info("generating {} ",i);
                        sink.next(i);
                    }
                    sink.complete();
                })
                .doOnNext(v->log.info("value : {}",v))
                .doFirst(()->log.info("first1 -> {}",Thread.currentThread().isVirtual()))
                .subscribeOn(Schedulers.boundedElastic())
                .doFirst(()->log.info("first2"));

        Runnable runnable1 = () -> flux.subscribe(Util.subscriber("sub1"));

        Thread.ofPlatform().start(runnable1);

        Util.sleepSeconds(2);
    }
}
