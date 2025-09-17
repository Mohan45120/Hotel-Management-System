package com.factory;

public class Main {
    public static void main(String[] args) {
        Shape circle=Factory.getShape("Circle");
        circle.draw();
        Shape triangle=Factory.getShape("Triangle");
        triangle.draw();
        Shape square=Factory.getShape("Square");
        square.draw();
    }
}
