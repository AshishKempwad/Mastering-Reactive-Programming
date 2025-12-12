package com.akempwad.sec09.helper;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Emirates{

    private static final String AIRLINE = "Emirates";

    public static Flux<Flight> getFlights() {
        return Flux.range(1, Util.getFaker().random().nextInt(2,10))
                .delayElements(Duration.ofMillis(Util.getFaker().random().nextInt(200,1000)))
                .map(i->new Flight(AIRLINE,Util.getFaker().random().nextInt(300,1000)))
                .transform(Util.fluxLogger(AIRLINE));
    }
}
