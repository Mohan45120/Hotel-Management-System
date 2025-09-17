package com.prototype;

public class Main {

    public static void main(String[] args) {
        Employee e1=new Employee(10,"Jhon",5000);
        System.out.println(e1);
        Employee e2=(Employee)e1.clone();
        System.out.println(e1==e2);
    }
}
