package com.akempwad.sec10;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.time.Duration;

public class Lec01Buffer {

    public static void main(String[] args) {
        // demo1();
       // demo2();
       // demo3();
       // demo4();
        demo5();
        Util.sleepSeconds(20);
    }

    private static void demo5() {
       //Same as demo4(), but here we have a timeout as well with the buffer size.
        eventStreamWithIssues()
                .bufferTimeout(3,Duration.ofSeconds(1))  //either every 3 items or max 1 sec
                .subscribe(Util.subscriber());
    }

    private static void demo4() {
        //This is same as demo2(), but here we are calling
        // from different publisher which has concatenated with flux.never(),
        // which will never produce any output, hence the buffer will keep on waiting
        // - it will create first 3 batches [0,1,2][3,4,5][6,7,8][9,_,_]
        // but keeps waiting for next 2 events to include with 9.
        // Hence, we never receive that batch ever. This is a serious issue,
        // because for some reason few calls don't return we might keep
        // waiting on them forever and even the events after that will not be caught.
        eventStreamWithIssues()
                .buffer(3)
                .subscribe(Util.subscriber());
    }
    private static void demo3() {
        //Take all the events generated every 500 ms
        eventStream()
                .buffer(Duration.ofMillis(500))
                .subscribe(Util.subscriber());
    }

    private static void demo2() {
        //Take it in parts of 3
        eventStream()
                .buffer(3)
                .subscribe(Util.subscriber());
    }

    private static void demo1() {
        //We will never see the output because, the buffer will keep on waiting for all the data.
        eventStream()
                .buffer()
                .subscribe(Util.subscriber());
    }

    private static Flux<String> eventStream() {
        return Flux.interval(Duration.ofMillis(200))
                //  .take(10)
                .map(i -> "event-" + i);

    }

    private static Flux<String> eventStreamWithIssues(){
        return Flux.interval(Duration.ofMillis(200))
                .take(10)
                .concatWith(Flux.never())   //Extra line - used for testing or creating empty cases
                .map(i -> "event-" + i);
    }

}
