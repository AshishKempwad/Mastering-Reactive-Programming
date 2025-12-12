package com.akempwad.sec04;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

public class Lec01FluxCreate {
    public static void main(String[] args) {
        Flux.create(fluxSink -> {
            String country;
            do{
                country = Util.getFaker().country().name();
                fluxSink.next(country);
            }while(!country.equalsIgnoreCase("india"));
            fluxSink.complete();
        }).subscribe(Util.subscriber());
    }
}
