package com.akempwad.sec03;

import com.akempwad.common.Util;
import com.github.javafaker.Faker;
import reactor.core.publisher.Flux;

public class Lec05FluxRange {
    public static void main(String[] args) {

       Flux.range(1,10)
               .map(i->Util.getFaker().name().firstName())
               .subscribe(Util.subscriber());
    }
}
