package com.akempwad.sec09.helper;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class AmericanAirlines {

    private static final String AIRLINE = "AmericanAirlines";

    public static Flux<Flight> getFlights() {
        return Flux.range(1, Util.getFaker().random().nextInt(6,10))
                .delayElements(Duration.ofMillis(Util.getFaker().random().nextInt(200,1200)))
                .map(i->new Flight(AIRLINE,Util.getFaker().random().nextInt(400,1800)))
                .transform(Util.fluxLogger(AIRLINE));
    }
}
