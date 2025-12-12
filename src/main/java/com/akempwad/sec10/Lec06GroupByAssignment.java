package com.akempwad.sec10;

import com.akempwad.common.Util;
import com.akempwad.sec10.assignment.groupby.OrderProcessingService;
import com.akempwad.sec10.assignment.groupby.PurchaseOrder;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.List;

public class Lec06GroupByAssignment {

    public static void main(String[] args) {

        orderStream()
                .filter(OrderProcessingService.canProcess())
                .groupBy(x-> x.category())
                .flatMap(gf->gf.transform(OrderProcessingService.getProcessor(gf.key())))
                .subscribe(Util.subscriber());

        Util.sleepSeconds(20);

    }

    private static Flux<PurchaseOrder> orderStream(){
        return Flux.interval(Duration.ofMillis(200))
                .map(i->PurchaseOrder.createOrder());
    }
}
