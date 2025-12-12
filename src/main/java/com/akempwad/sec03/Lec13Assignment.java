package com.akempwad.sec03;

import com.akempwad.common.Util;
import com.akempwad.sec03.assignment.StockPriceObserver;
import com.akempwad.sec03.client.ExternalServiceClient;

public class Lec13Assignment {

    public static void main(String[] args) {
        var client = new ExternalServiceClient();
        var subscriber = new StockPriceObserver();
        client.getPriceChanges()
                .subscribe(subscriber);

        Util.sleepSeconds(20);

    }
}
