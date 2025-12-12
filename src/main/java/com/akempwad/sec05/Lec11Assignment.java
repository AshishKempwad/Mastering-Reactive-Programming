package com.akempwad.sec05;

import com.akempwad.common.Util;
import com.akempwad.sec05.assignment.ExternalServiceClient;

public class Lec11Assignment {

    public static void main(String[] args) {
        var client = new ExternalServiceClient();
        for(int i=0;i<5;i++) {
            client.getProductName(i)
                    .subscribe(Util.subscriber());
        }
        Util.sleepSeconds(3);
    }
}
