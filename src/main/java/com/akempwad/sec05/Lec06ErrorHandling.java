package com.akempwad.sec05;


import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* In traditional programming we have try catch block to handle the exceptions
In reactive programming, we have few of the operators to handle the errors like onErrorReturn()
We can have bunch of onErrorReturns
* */
public class Lec06ErrorHandling {

    private static final Logger log = LoggerFactory.getLogger(Lec06ErrorHandling.class);

    public static void main(String[] args) {
        //onErrorReturnFunction(()
       // onErrorResumeFunction();
        //onErrorCompleteFunction();
        onErrorContinue();
    }

    //When you want to return a hardcoded value / simple computation
    private static void onErrorReturnFunction(){
        //We are introducing the error like(divide by zero in map),
        //In order to handle that we use operators like onError
        Flux.range(1,10)
                .map(i->i == 5 ? 5/0 : i)
                .onErrorReturn(IllegalArgumentException.class,-1)
                .onErrorReturn(ArithmeticException.class,-2)
                .onErrorReturn(-3)
                .subscribe(Util.subscriber());
    }

    //When you have to use another publisher in case of error
    private static void onErrorResumeFunction(){

        Mono.error(new RuntimeException())
                .onErrorResume(ArithmeticException.class,ex -> fallback1())
                .onErrorResume(ex ->fallback2())
                .onErrorReturn(-1)
                .subscribe(Util.subscriber());
    }

    private static void onErrorCompleteFunction(){
        Mono.just(1)
                .onErrorComplete()
                .subscribe(Util.subscriber());
    }


    //In order to continue even when error occurs, we use onErrorContinue.
    //We log the error and then continue.
    private static void onErrorContinue(){
        Flux.range(1,10)
                .map(i -> i == 5 ? 5/0 : i)
                .onErrorContinue((ex,obj)->log.error("Error {}, occurred due to {}, ",ex,obj))
                .subscribe(Util.subscriber());
    }


    //These are just fallback logics (consider them like microservices)
    private static Mono<Integer> fallback1(){
        return Mono.fromSupplier(()->Util.getFaker().random().nextInt(10,100));
    }

    private static Mono<Integer> fallback2(){
        return Mono.fromSupplier(()->Util.getFaker().random().nextInt(100,1000));
    }
}
