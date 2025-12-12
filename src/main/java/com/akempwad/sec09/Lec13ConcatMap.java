package com.akempwad.sec09;

import com.akempwad.common.Util;
import com.akempwad.sec09.assignment.ExternalServiceClient;
import reactor.core.publisher.Flux;

public class Lec13ConcatMap {
    public static void main(String[] args) {
        var client = new ExternalServiceClient();
//Similar to flatMap but just that it is sequential execution
        Flux.range(1, 10)
                .concatMap(x -> client.getProduct(x))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(20);
    }

}
