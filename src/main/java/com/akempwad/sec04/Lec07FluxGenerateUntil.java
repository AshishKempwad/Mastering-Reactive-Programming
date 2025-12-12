package com.akempwad.sec04;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

public class Lec07FluxGenerateUntil {

    //Problem Statement:
    // Generate country names until we get "Canada"

    public static void main(String[] args) {
       // demo1();
        demo2();
    }


    //Two different ways to emit until a condition is met

    private static void demo1(){
        Flux.generate(synchronousSink -> {
            var country = Util.getFaker().country().name();
            synchronousSink.next(country);
            if(country.equalsIgnoreCase("canada")){
                synchronousSink.complete();
            }
        }).subscribe(Util.subscriber());
    }

    private static void demo2(){
        Flux.<String>generate(synchronousSink -> {
            var country = Util.getFaker().country().name();
            synchronousSink.next(country);
        }).takeUntil(c -> c.equals("Canada"))
                .subscribe(Util.subscriber());
    }
}
