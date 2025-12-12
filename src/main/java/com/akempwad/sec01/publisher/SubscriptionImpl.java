package com.akempwad.sec01.publisher;

import com.akempwad.sec01.subscriber.SubscriberImpl;
import com.github.javafaker.Faker;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SubscriptionImpl implements Subscription {

    private static final Logger log = LoggerFactory.getLogger(SubscriberImpl.class);
    private final Subscriber<? super String> subscriber;
    private boolean isCanceled;
    private static final int MAX_ITEMS = 10;
    private int count = 0;
    private final Faker faker;

    public SubscriptionImpl(Subscriber<? super String> subscriber){
        this.subscriber=subscriber;
        this.faker = Faker.instance();
    }
    @Override
    public void request(long requested) {
        if(isCanceled){
            return;
        }
        log.info("subscriber requested {} items", requested);
        if(requested > MAX_ITEMS){
            this.subscriber.onError(new RuntimeException("validation failed"));
            this.isCanceled=true;
            return;
        }
        for(int i=0;i<requested && count < MAX_ITEMS ; i++){
            count++;
            this.subscriber.onNext(this.faker.internet().emailAddress());
        }
        if(count == MAX_ITEMS){
            log.info("no more data to produce");
            this.subscriber.onComplete();
            this.isCanceled = true;
        }
    }

    @Override
    public void cancel() {
      log.info("subscriber has cancelled");
      isCanceled = true;
    }
}
