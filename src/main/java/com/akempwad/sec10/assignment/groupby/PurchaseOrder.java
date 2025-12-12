package com.akempwad.sec10.assignment.groupby;

import com.akempwad.common.Util;

public record PurchaseOrder(String item,
                            String category,
                            Integer price) {

    public static PurchaseOrder createOrder(){

        var order = Util.getFaker().commerce();
        return new PurchaseOrder(order.productName(), order.department(), Util.getFaker().random().nextInt(10,100));

    }
}


