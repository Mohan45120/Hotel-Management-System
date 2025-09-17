package com.prototype;

public class Employee implements Prototype{
    private Integer id;
    private String name;
    private Integer salary;

    public Employee(Integer id,String name,Integer salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    @Override
    public Prototype clone() {
        return new Employee(id,name,salary);
    }

    public void showDetails(){
        System.out.println(this.id+" "+this.name+" "+this.salary);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
