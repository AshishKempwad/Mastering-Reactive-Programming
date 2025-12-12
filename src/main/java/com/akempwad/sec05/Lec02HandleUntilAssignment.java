package com.akempwad.sec05;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

public class Lec02HandleUntilAssignment {

    // Generate country names until we get "Canada" using handle operator

    public static void main(String[] args) {
        demo1();
    }

    private static void demo1(){
        Flux.<String>generate(sink->{
            var country = Util.getFaker().country().name();
            sink.next(country);
        }).handle((item,sink)->{
            sink.next(item);
            if(item.equalsIgnoreCase("canada")){
                sink.complete();
            }
        }).subscribe(Util.subscriber());
    }

}
