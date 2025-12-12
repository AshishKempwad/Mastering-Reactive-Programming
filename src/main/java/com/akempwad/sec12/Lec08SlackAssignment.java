package com.akempwad.sec12;

import com.akempwad.common.Util;
import com.akempwad.sec12.assignment.SlackMember;
import com.akempwad.sec12.assignment.SlackRoom;

public class Lec08SlackAssignment {

    public static void main(String[] args) {
        var room = new SlackRoom("reactor",true);
        var sam = new SlackMember("sam");
        var jake = new SlackMember("jake");
        var mike = new SlackMember("mike");


        //add 2 members to the group
        room.addMember(sam);
        room.addMember(jake);

        sam.says("Hi all...");
        Util.sleepSeconds(4);

        jake.says("hey");
        sam.says("I simply wanted to say Hi");
        Util.sleepSeconds(4);

        room.addMember(mike);
        mike.says("hey guys.. glad to be here...");

    }
}
