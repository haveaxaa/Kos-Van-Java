package main;

import abstractclass.user;
import subclass.admin;
import subclass.penghuni;

public class Polymorphism {
    public static void main(String[] args) {
        user u1 = new admin("Insan");
        user u2 = new penghuni("Budi");

        System.out.println(u1.getRole());
        System.out.println(u2.getRole());
    }
}
