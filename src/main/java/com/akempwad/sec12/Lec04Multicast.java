package com.akempwad.sec12;

import com.akempwad.common.Util;
import reactor.core.publisher.Sinks;

public class Lec04Multicast {

    public static void main(String[] args) {
        demo1();
      //  demo2();
    }

    //In multicast, the backpressure has bounded queue
    //Multicast doesn't support the late subscribers

    private static void demo1(){
        //Sink is a handle through which we would push items
        var sink = Sinks.many().multicast().onBackpressureBuffer();

        //flux is a handle through which subscribers will receive items
        var flux = sink.asFlux();

        flux.subscribe(Util.subscriber("sam"));
        flux.subscribe(Util.subscriber("mike"));

        sink.tryEmitNext("hi");
        sink.tryEmitNext("how are you");
        sink.tryEmitNext("?");

    }


    //Late subscribers will not receive the older messages
    private static void demo2(){
        //Sink is a handle through which we would push items
        var sink = Sinks.many().multicast().onBackpressureBuffer();

        //flux is a handle through which subscribers will receive items
        var flux = sink.asFlux();

        flux.subscribe(Util.subscriber("sam"));
        flux.subscribe(Util.subscriber("mike"));
        sink.tryEmitNext("hi");
        sink.tryEmitNext("how are you");
        sink.tryEmitNext("?");

        Util.sleepSeconds(2);

        flux.subscribe(Util.subscriber("jake"));
        sink.tryEmitNext("new message");

    }
}
