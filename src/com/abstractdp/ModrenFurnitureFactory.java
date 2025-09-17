package com.abstractdp;

public class ModrenFurnitureFactory implements FurnitureFactory{

    @Override
    public Chair createChair() {
        return new ModrenChair();
    }

    @Override
    public Sofa createSofa() {
        return new ModrenSofa();
    }
}
