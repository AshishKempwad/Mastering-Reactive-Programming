package com.akempwad.sec04;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

public class Lec05TakeOperator {
    public static void main(String[] args) {
        //take();
        //takeWhile();
        takeUntil();
    }

    private static void take(){
        Flux.range(1,10)
                .log("take")
                .take(3)
                .log("sub")
                .subscribe(Util.subscriber());
    }

    private static void takeWhile(){
        Flux.range(1,10)
                .log("take")
                .takeWhile(i->i<5) // takes values while condition is true
                .log("sub")
                .subscribe(Util.subscriber());
    }

    private static void takeUntil(){
        Flux.range(1,10)
                .log("take")
                .takeUntil(i->i<5) // takes values until condition is true
                .log("sub")
                .subscribe(Util.subscriber());
    }
}
