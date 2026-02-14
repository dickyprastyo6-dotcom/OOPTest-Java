package org.example;

public class Abstraction extends BaseModel.Kendaraan implements BaseModel.TipeKendaraan {

    @Override
    void draw() {
        System.out.println(" Nama Kendaraan Bermotor ");
    }

    @Override
    public void sound() {
        System.out.println("Model Kendaraan Bermotor");
    }

    public static void main(String[] args) {
        Abstraction shape = new Abstraction();

        shape.draw();
        shape.sound();
    }
}