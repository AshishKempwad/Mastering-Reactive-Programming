package com.akempwad.sec07;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

public class Lec01DefaultBehaviorDemo {

    private static final Logger log = LoggerFactory.getLogger(Lec01DefaultBehaviorDemo.class);

    public static void main(String[] args) {

        var flux = Flux.create(sink->{
            for(int i=0;i<3;i++){
                log.info("generating: {}",i);
                sink.next(i);
            }
            sink.complete();
        }).doOnNext(v->log.info("value: {}",v));

        //flux.subscribe(Util.subscriber());  //By Default it runs on main thread

        Runnable runnable = () -> flux.subscribe(Util.subscriber("sub1"));
        Thread.ofPlatform().start(runnable); //JAVA 19

        //BEFORE JAVA 19 - new Thread(runnable).start();

    }
}
