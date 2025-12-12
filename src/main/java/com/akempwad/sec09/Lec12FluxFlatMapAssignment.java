package com.akempwad.sec09;

import com.akempwad.common.Util;
import com.akempwad.sec09.assignment.ExternalServiceClient;
import reactor.core.publisher.Flux;

public class Lec12FluxFlatMapAssignment {

    public static void main(String[] args) {
        var client = new ExternalServiceClient();
//Same functionality as in Lec08ZipAssignment
        //There we were doing with for loop and here we are doing with a flux range and flat map
        Flux.range(1, 10)
                .flatMap(x -> client.getProduct(x))
                .subscribe(Util.subscriber());


        Util.sleepSeconds(2);
    }
}
