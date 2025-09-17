package com.builder;

public class Main {

    public static void main(String[] args) {
        Employee e=new Employee.EmployeeBuilder()
                .setId(101)
                .setName("jhon")
                .setSalary(50000)
                .build();
        System.out.println(e);
    }
}
