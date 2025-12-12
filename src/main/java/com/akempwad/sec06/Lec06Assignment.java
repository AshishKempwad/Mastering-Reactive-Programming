package com.akempwad.sec06;

import com.akempwad.common.Util;
import com.akempwad.sec06.assignment.ExternalServiceClient;
import com.akempwad.sec06.assignment.InventoryService;
import com.akempwad.sec06.assignment.Order;
import com.akempwad.sec06.assignment.RevenueService;

public class Lec06Assignment {

    public static void main(String[] args) {
        var client = new ExternalServiceClient();
        var inventoryService = new InventoryService();
        var revenueService = new RevenueService();

        client.orderStream().subscribe(order->inventoryService.consume(order));
        client.orderStream().subscribe(order-> revenueService.consume(order));

        inventoryService.stream()
                .subscribe(Util.subscriber("inventory"));

        revenueService.stream()
                .subscribe(Util.subscriber("revenue"));

        Util.sleepSeconds(30);


    }
}
