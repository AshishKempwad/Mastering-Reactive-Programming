package com.akempwad.sec06;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec02HotPublisher {
    private static final Logger log = LoggerFactory.getLogger(Lec02HotPublisher.class);

    public static void main(String[] args) {
        //var movieFlux = movieStream(); - Cold Publisher (Like Netflix)
        var movieFlux = movieStream().share(); //Hot Publisher (Like TV Serial)

        //share() is like publish().refCount(1)

        Util.sleepSeconds(2);
        movieFlux.subscribe(Util.subscriber("Ash"));

        Util.sleepSeconds(2);
        movieFlux.subscribe(Util.subscriber("Ish"));

        Util.sleepSeconds(10);
    }

    private static Flux<String> movieStream(){
        return Flux.generate(
                ()->{
                    log.info("received the request");
                    return 1;
                },
                (state,sink)->{
                    var scene = "movie scene "+state;
                    log.info("playing {} ",scene);
                    sink.next(scene);
                    return ++state;
                }
        ).take(10)
                .delayElements(Duration.ofSeconds(1))
                .cast(String.class);
    }
}
