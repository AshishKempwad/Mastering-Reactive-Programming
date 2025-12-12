package com.akempwad.sec09;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

public class Lec03ConcatWith {

    private static final Logger log = LoggerFactory.getLogger(Lec03ConcatWith.class);

    public static void main(String[] args) {
        demo2();

        Util.sleepSeconds(3);
    }

    private static void demo1(){
        producer1()
                .concatWithValues(-1,0)
                .subscribe(Util.subscriber());
    }

    private static void demo2(){
        producer2()
                .concatWith(producer1())
                .take(2)
                .subscribe(Util.subscriber());
    }

    private static void demo3(){
        Flux.concat(producer1(),producer2())
                .subscribe(Util.subscriber());
    }

    private static Flux<Integer> producer1(){
        return Flux.just(1,2,3)
                .doOnSubscribe(s->log.info("subscribing to producer1"))
                .delayElements(Duration.ofMillis(10));
    }

    private static Flux<Integer> producer2(){
        return Flux.just(51,52,53)
                .doOnSubscribe(s->log.info("subscribing to producer2"))
                .delayElements(Duration.ofMillis(10));
    }
}
