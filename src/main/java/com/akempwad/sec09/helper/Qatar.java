package com.akempwad.sec09.helper;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Qatar {
    private static final String AIRLINE = "Qatar";

    public static Flux<Flight> getFlights() {
        return Flux.range(1, Util.getFaker().random().nextInt(3,5))
                .delayElements(Duration.ofMillis(Util.getFaker().random().nextInt(300,800)))
                .map(i->new Flight(AIRLINE,Util.getFaker().random().nextInt(600,1200)))
                .transform(Util.fluxLogger(AIRLINE));
    }
}
