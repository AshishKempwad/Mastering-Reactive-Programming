package com.akempwad.sec11;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

public class Lec04Example {

    public static void main(String[] args) {
        repeatExample()
                .subscribe(Util.subscriber());

        retryExample()
                .subscribe(Util.subscriber());


        Util.sleepSeconds(10);
    }

    private static Flux<String> repeatExample(){
        return Flux.just("a")
                .repeat(1)
                .repeat(2); //Each repeat adds on -> it multiplies
    }

    private static Flux<String> retryExample(){    /// /retry produces output only once, works only when it receives an error and completes it
        return Flux.just("a")
                .retry(1)
                .retry(2);

    }

}
