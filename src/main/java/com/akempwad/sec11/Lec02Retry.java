package com.akempwad.sec11;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicInteger;

public class Lec02Retry {
    /*
    Retry operator simply resubscribes when it sees error signal
    * */

    private static final Logger log = LoggerFactory.getLogger(Lec02Retry.class);

    public static void main(String[] args) {
        //demo1();
        demo2();
       // demo3();

        Util.sleepSeconds(10);
    }

    private static void demo1() {
        getCountryName()
                .retry(3)  //Tries again whenever it sees an error, till 3 times.
                .subscribe(Util.subscriber());
    }

    private static void demo2() {
        getCountryName()
                .retryWhen(Retry.fixedDelay(2, Duration.ofSeconds(1))
                        .doBeforeRetry(rs -> log.info("retrying")) //tries at max 2 times with a delay of 1 min between
                        .onRetryExhaustedThrow((spec,signal)->signal.failure()))   //it absorbs the error thrown by retry and only gives original error

                .subscribe(Util.subscriber());
    }

    private static void demo3() {
        getCountryName()
                .retryWhen(Retry.fixedDelay(3, Duration.ofSeconds(1))
                        .filter(ex -> IllegalArgumentException.class.equals(ex.getClass()))  //Repeats only if it sees IllegalArg Exception,not for any other exceptions/errors
                ).subscribe(Util.subscriber());
    }

    private static Mono<String> getCountryName() {
        var atomicInteger = new AtomicInteger(0);
        return Mono.fromSupplier(() -> {
                    if (atomicInteger.incrementAndGet() < 3) { //It is fail for first 3 times
                        throw new RuntimeException("oops");
                    }
                    return Util.getFaker().country().name();
                }).doOnError(err -> log.info("ERROR: {}", err.getMessage()))
                .doOnSubscribe(s -> log.info("subscribing"));
    }
}
