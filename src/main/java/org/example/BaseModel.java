package org.example;

public class BaseModel {
    public void berjalan() {
        System.out.println("Mobil ini berjalan dari Sub Class");
    }

    public static abstract class Kendaraan { // Class abstrak
        abstract void draw();
    }

    interface TipeKendaraan { //interface
        void sound();
    }
}
