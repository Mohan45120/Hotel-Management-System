package com.factory;

public class Factory {

    public static Shape getShape(String input){

        if (input.equalsIgnoreCase("TRIANGLE")){
            return new Triangle();
        } else if (input.equalsIgnoreCase("CIRCLE")) {
            return new Circle();
        } else if (input.equalsIgnoreCase("SQUARE")) {
            return new Square();
        }
        return null;
    }
}
