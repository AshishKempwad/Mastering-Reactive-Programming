package com.akempwad.sec06;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec03HotPublisherAutoConnect {
    private static final Logger log = LoggerFactory.getLogger(Lec03HotPublisherAutoConnect.class);

    //HOT PUBLISHER - LIKE MOVIE THEATRE
    //COLD PUBLISHER - LIKE NETFLIX. AND BY DEFAULT IT IS ALWAYS COLD PUBLISHER
    public static void main(String[] args) {
     //When autoConnect = 0, that means autoconnect and keep on executing till end even when there are 0 subscribers.
        //Its like real hot hot publisher

        var movieFlux = movieStream().publish().autoConnect(0);


        Util.sleepSeconds(2);
        movieFlux.take(4)
                .subscribe(Util.subscriber("Ash"));

        Util.sleepSeconds(3);
        movieFlux.take(3)
                .subscribe(Util.subscriber("Ish"));

        Util.sleepSeconds(15);



    }

    private static Flux<String> movieStream() {
        return Flux.generate(() -> {
                            log.info("received request");
                            return 1;
                        },
                        (state, sink) -> {
                            var scene = "movie scene " + state;
                            log.info("playing {} ", scene);
                            sink.next(scene);
                            return ++state;
                        }).take(10)
                .delayElements(Duration.ofSeconds(1))
                .cast(String.class);
    }


}
