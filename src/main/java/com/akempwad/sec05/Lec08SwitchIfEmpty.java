package com.akempwad.sec05;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

public class Lec08SwitchIfEmpty {

    public static void main(String[] args) {
       /*We have switchIfEmpty, to divert to the fallback logic, incase we have empty
        We use such type of things mostly during using redis+database.
        If redis return empty, we would want to hit the database

        The difference between defaultIfEmpty and switchIfEmpty is that,
        defaultIfEmpty - Is for return some fixed value
        switchIfEmpty - Is for calling some fallback logic
        */
        Flux.range(1,10)
                .filter(i->i > 10)
                .switchIfEmpty(fallback())
                .subscribe(Util.subscriber());
    }

    private static Flux<Integer> fallback(){
        return Flux.range(100,3);
    }
}
