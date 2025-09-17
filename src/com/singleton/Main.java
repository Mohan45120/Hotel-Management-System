package com.singleton;

public class Main {

    public static void main(String[] args) {
        Singleton s1=Singleton.getInstance();
        s1.showDetails();
        Singleton s2=Singleton.getInstance();
        System.out.println(s1==s2);
    }
}
