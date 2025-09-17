package com.abstractdp;

public class Main {
    public static void main(String[] args) {
        FurnitureFactory factory=null;

        factory=new VictorianFurnitureFactory();
        Chair victorianChair=factory.createChair();
        victorianChair.create();
        Sofa victorianSofa=factory.createSofa();
        victorianSofa.create();

        System.out.println();

        factory=new ModrenFurnitureFactory();
        Chair modrenCair =factory.createChair();
        modrenCair.create();
        Sofa modrenSofa=factory.createSofa();
        modrenSofa.create();
    }
}
