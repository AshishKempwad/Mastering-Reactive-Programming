package com.akempwad.sec03;

import com.akempwad.common.Util;
import com.akempwad.sec03.client.ExternalServiceClient;

public class Lec08NonBlockingStreamMessages {
    public static void main(String[] args) {
        var client = new ExternalServiceClient();
        client.getNames()
                .subscribe(Util.subscriber());

        Util.sleepSeconds(6);
    }
}
