package com.akempwad.sec02;

import com.akempwad.common.Util;
import com.akempwad.sec02.assignment.FileServiceImpl;

public class Lec12Assignment {
    public static void main(String[] args) {

        var fileService = new FileServiceImpl();

        fileService.write("file.txt","This is a dummy test file created for testing.")
                .subscribe(Util.subscriber());

        fileService.read("file.txt")
                .subscribe(Util.subscriber());

        fileService.delete("file.txt")
                .subscribe(Util.subscriber());
    }
}
