package com.builder;

public class Employee {

    private Integer id;
    private String name;
    private Integer salary;

    public Employee(EmployeeBuilder builder){
        this.id=builder.id;
        this.name=builder.name;
        this.salary=builder.salary;
    }

    public static class EmployeeBuilder{
        private Integer id;
        private String name;
        private Integer salary;

        public EmployeeBuilder setId(Integer id) {
            this.id = id;
            return this;
        }

        public EmployeeBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public EmployeeBuilder setSalary(Integer salary) {
            this.salary = salary;
            return this;
        }

        public Employee build(){
            return new Employee(this);
        }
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
