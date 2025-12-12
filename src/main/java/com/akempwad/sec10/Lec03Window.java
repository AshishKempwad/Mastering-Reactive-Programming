package com.akempwad.sec10;

import com.akempwad.common.Util;
import io.netty.handler.codec.compression.ZstdOptions;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

public class Lec03Window {

    public static void main(String[] args) {
        eventStream()
                .window(5)
                .flatMap(x->processEvents(x))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(10);
    }

    private static Flux<String> eventStream(){
        return Flux.interval(Duration.ofMillis(200))
                .map(i->"event-"+i);
    }

    private static Mono<Void> processEvents(Flux<String> flux){
        return flux.doOnNext(e->System.out.print("*"))
                .doOnComplete(()->System.out.println())
                .then();


    }

}
