package org.example;

public class InheritanceTest extends BaseModel{
    public static  void berhenti() {
        System.out.println(" Mobil berhenti dari Subclass");
    }

    public static void main(String[] args) {
        InheritanceTest mobil = new InheritanceTest(); //object
        mobil.berjalan(); // Pemanggil dari Parent Class
        mobil.berhenti(); // pemanggil Method dari SubClass
    }
}
