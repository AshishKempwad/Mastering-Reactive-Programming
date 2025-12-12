package com.akempwad.sec05;

import com.akempwad.common.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import java.util.function.Function;
import java.util.function.UnaryOperator;

public class Lec10Transform {

    private static final Logger log = LoggerFactory.getLogger(Lec10Transform.class);

    record Customer(int id, String name){}
    record PurchaseOrder(String productName,int price, int quantity){}



    public static void main(String[] args) {
        demo1();
        demo2(true);

    }


    //rather than adding or doing the same thing again and again,
    // we can combine it as a function and reuse that logic inside the transform wherever required
    private static void demo1(){
        getCustomers()
                .transform(addDebugger())
                .subscribe(); //No need for Util.subscriber to be passed as inside addDebugger we are
                             // doing similar flow of publisher and subscriber
    }


    //In below use case, we are adding the transform based on certain logic, like based on flag value
    //Function.identity() - It simply means that return same thing without doing any operator,
    // just return the same calling object back - do nothing
    private static void demo2(Boolean isFlagEnabled){
        getCustomers()
                .transform(addDebugger())
                .subscribe();

        getPurchaseOrders()
                .transform(isFlagEnabled ? addDebugger() : Function.identity())
                .subscribe();

    }

    private static Flux<Customer> getCustomers(){
        return Flux.range(1,3)
                .map(i->new Customer(i, Util.getFaker().name().firstName()));
    }

    private static Flux<PurchaseOrder> getPurchaseOrders(){
        return Flux.range(1,3)
                .map(i-> new PurchaseOrder(Util.getFaker().commerce().productName(),i*10, i));
    }


    //UnaryOperator is nothing but a function whose input and output are of same type
    private static <T>UnaryOperator<Flux<T>> addDebugger(){
        return flux->flux
                .doOnNext(i -> log.info("received: {}",i))
                .doOnComplete(()->log.info("completed"))
                .doOnError(err -> log.error("error : ",err));
    }
}
