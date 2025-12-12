package com.akempwad.sec12;

import com.akempwad.common.Util;
import reactor.core.publisher.Sinks;

public class Lec02SinkUnicast {

    public static void main(String[] args) {
        // demo1();
        demo2();
    }


    //Unicast - It is Many to One. Here the subscriber can join late, we will store the data in memory till then
    //later he can receive it.
    //By default onBackpressureBuffer is unbounded queue.
    private static void demo1() {

        //handle through which we would push the items
        var sink = Sinks.many().unicast().onBackpressureBuffer();

        //handle through which subscribers will receive items
        var flux = sink.asFlux();

        sink.tryEmitNext("hi");
        sink.tryEmitNext("how are you");
        sink.tryEmitNext("?");

        //here we are joining after the data has been emited.
        //We are subscribing after the sink emit, we are still
        // receiving the data because it will be stored in the memory in case of unicast.
        flux.subscribe(Util.subscriber("sam"));

    }


    private static void demo2() {

        //handle through which we would push the items
        var sink = Sinks.many().unicast().onBackpressureBuffer();

        //handle through which subscribers will receive items
        var flux = sink.asFlux();

        sink.tryEmitNext("hi");
        sink.tryEmitNext("how are you");
        sink.tryEmitNext("?");

        //here we are joining after the data has been emited.
        //We are subscribing after the sink emit, we are still
        // receiving the data because it will be stored in the memory in case of unicast.
        flux.subscribe(Util.subscriber("sam"));


        //Adding another subscriber - IT WILL FAIL - THROW ERROR
        //As in unicast only allow 1 subscriber
        flux.subscribe(Util.subscriber("mike"));

    }
}
