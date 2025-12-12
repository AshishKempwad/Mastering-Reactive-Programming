package com.akempwad.sec05;

import com.akempwad.common.Util;
import reactor.core.publisher.Mono;

import java.time.Duration;

public class Lec09Timeout {

    public static void main(String[] args) {
        //demo1();
        demo2();
        Util.sleepSeconds(2);
    }

    /*Say, we want to wait for just 1 sec for any calls, we can use the timeout
    * */
    private static void demo1(){
        mainService()
                .timeout(Duration.ofSeconds(1))
                .subscribe(Util.subscriber());
    }

    /*Say, we want to wait for just 1 sec for any calls, we can use the timeout
     * */
    private static void demo2(){
         mainService()
                 .timeout(Duration.ofSeconds(1),fallback())  //Incase the service takes more than 1 sec, we redirect to the fallback service
                 .subscribe(Util.subscriber());
    }

    private static Mono<String> mainService(){
        return Mono.fromSupplier(()->"Main service " + Util.getFaker().commerce().productName())
                .delayElement(Duration.ofMillis(1100));
    }

    private static Mono<String> fallback(){
        return Mono.fromSupplier(()->"From fallback service "+ Util.getFaker().commerce().productName())
                .delayElement(Duration.ofMillis(900));
    }
}
