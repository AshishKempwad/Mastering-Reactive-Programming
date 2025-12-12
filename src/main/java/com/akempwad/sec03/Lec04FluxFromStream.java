package com.akempwad.sec03;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.util.List;

public class Lec04FluxFromStream {
    public static void main(String[] args) {

        var list = List.of(1,2,3,4,5);

        //rather than just passing the stream we are passing
        // a supplier of stream, because stream can be consumed only
        // once and supplier will create a new stream for each subscription
        var flux = Flux.fromStream(()->list.stream());

        flux.subscribe(Util.subscriber("sub1"));
        flux.subscribe(Util.subscriber("sub2"));


    }
}
