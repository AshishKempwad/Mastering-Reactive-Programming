package com.akempwad.sec07;

import com.akempwad.common.Util;
import com.akempwad.sec07.client.ExternalServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Lec06EventLoopIssueFix {

    private static final Logger log = LoggerFactory.getLogger(Lec06EventLoopIssueFix.class);

    public static void main(String[] args) {
        var client = new ExternalServiceClient();

        log.info("starting");
        for(int i=0;i<=5;i++){
            client.getProductName(i)
                    .map(m->process(m)) //Method Refernece equivalent - .map(Lec06EventLoopIssueFix::process)
                    .subscribe(Util.subscriber());
        }

        Util.sleepSeconds(10);
    }

    private static String process(String input){
        Util.sleepSeconds(1);
        return "processed "+input;
    }
}

