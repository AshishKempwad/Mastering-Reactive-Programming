package com.akempwad.sec09;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

public class Lec05Merge {

    private static final Logger log = LoggerFactory.getLogger(Lec05Merge.class);

    public static void main(String[] args) {
      //  demo1();
        demo2();

        Util.sleepSeconds(3);
    }

    private static void demo1(){
        Flux.merge(producer1(),producer2(),producer3())
                .take(2)
                .subscribe(Util.subscriber());
    }

    //Behaviour of both demo1 and demo2 are same. No difference in output.
    //It is just a different way of implementation
    private static void demo2(){
        producer1().mergeWith(producer2())
                .mergeWith(producer3())
                .take(2)
                .subscribe(Util.subscriber());
    }

/* We have created a method called fluxLogger in Util package.
It is nothing but a combined way to log the stuff rather than doing it individually everywhere
* */

    private static Flux<Integer> producer1(){
        return Flux.just(1,2,3)
                .transform(Util.fluxLogger("producer1"))
                .delayElements(Duration.ofMillis(10));
    }

    private static Flux<Integer> producer2(){
        return Flux.just(51,52,53)
                .transform(Util.fluxLogger("producer2"))
                .delayElements(Duration.ofMillis(10));
    }

    private static Flux<Integer> producer3(){
        return Flux.just(11,12,13)
                .transform(Util.fluxLogger("producer3"))
                .delayElements(Duration.ofMillis(10));
    }
}
