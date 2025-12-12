package com.akempwad.sec03;

import com.akempwad.common.Util;
import com.akempwad.sec03.helper.NameGenerator;

public class Lec07FluxVsList {

    public static void main(String[] args) {
//        var list = NameGenerator.getNamesList(10);
//        System.out.println("List: " + list);

        var list1 = NameGenerator.getNameFlux(10);
        list1.subscribe(Util.subscriber());
    }

    }

