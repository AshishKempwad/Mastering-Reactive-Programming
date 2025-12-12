package com.akempwad.sec11;


import com.akempwad.common.Util;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

/* Repeat operator simply resubscribes when it sees complete signal, it does not like error signal
 * */
public class Lec01Repeat {

    public static void main(String[] args) {
        //demo1();
        // demo2();
        // demo3();
        //  demo4();
        demo5();

        Util.sleepSeconds(20);
    }

    private static void demo1() {
        getCountryName()
                .repeat(3) //It will be 1 + 3 (One original and 3 repeats)
                .subscribe(Util.subscriber());
    }

    private static void demo2() {
        getCountryName()
                .repeat()
                .takeUntil(c -> c.equalsIgnoreCase("canada"))  //Stops the moment it receives Canada
                .subscribe(Util.subscriber());
    }

    private static void demo3() {
        var atomicInteger = new AtomicInteger(0);
        getCountryName()
                .repeat(() -> atomicInteger.incrementAndGet() < 3) //It also accepts a predicate
                .subscribe(Util.subscriber());
    }

    private static void demo4() {
        getCountryName()
                .repeatWhen(flux -> flux.delayElements(Duration.ofSeconds(2))) //Can also have repeat after certain duration
                .subscribe(Util.subscriber());
    }

    private static void demo5() {      /// Just like Mono, repeat also works with Flux
        Flux.just(1, 2, 3)
                .repeat(3)
                .subscribe(Util.subscriber());
    }

    private static Mono<String> getCountryName() {
        return Mono.fromSupplier(() -> Util.getFaker().country().name());  //non-blocking IO
    }
}
