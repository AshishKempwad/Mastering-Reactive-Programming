package com.akempwad.sec03.assignment;

import com.akempwad.sec01.publisher.SubscriptionImpl;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.Flow;

public class StockPriceObserver implements Subscriber<Integer> {

    private static final Logger log = LoggerFactory.getLogger(StockPriceObserver.class);
    private int quantity = 0;
    private int balance = 1000;
    private Subscription subscription;

    @Override
    public void onSubscribe(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
        this.subscription = subscription;
    }

    @Override
    public void onNext(Integer price) {

        if(price < 90 && balance >= price){
            quantity++;
            balance-=price;
            log.info("bought the stock at price: {} , total quantity: {}, remaining balance: {}", price, quantity, balance);
        }else if(price > 110 && quantity > 0){
            log.info("selling the stock at price: {} , total quantity before selling: {}", price, quantity);
            balance = balance + (price * quantity);
            quantity = 0;
            subscription.cancel();
            log.info("Profit made is: {}", balance - 1000);
        }
    }

    @Override
    public void onError(Throwable throwable) {
         log.error("Error",throwable);
    }

    @Override
    public void onComplete() {
          log.info("completed");
    }
}
