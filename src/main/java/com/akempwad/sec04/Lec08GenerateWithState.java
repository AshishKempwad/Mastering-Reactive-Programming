package com.akempwad.sec04;

import com.akempwad.common.Util;
import reactor.core.publisher.Flux;

import java.util.concurrent.atomic.AtomicInteger;

public class Lec08GenerateWithState {
    //Problem Statement:
    // Generate country names until we get "Canada" but at max we can emit 10 country names.
    //We need to stop emitting after 10 even if we don't get Canada or not.
    // And in case we get canada before 10 we should also stop emitting.
    public static void main(String[] args) {

        //We use flux with state to achieve this.
       Flux.generate(()->0,
               (counter,sink)->{
           var country = Util.getFaker().country().name();
           sink.next(country);
           counter++;
           if(counter == 10 || country.equalsIgnoreCase("canada")){
               sink.complete();
           }
           return counter;
               }).subscribe(Util.subscriber());
    }
}
