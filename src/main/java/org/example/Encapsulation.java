package org.example;

public class Encapsulation {
    private String name;

    // Setter untuk insert/update data
    public  void  setName(String name) {
        this.name = name;// this digunakan untuk membedakan antara atribut dan parameter
    }

    //Getter untuk mengambil data
    public String getName() {
        return  name;

    }

    public static void main(String[] args) {
        Encapsulation mobil =new Encapsulation(); //Object
        mobil.setName("Honda");// Memanggil Setter
        System.out.println("Nama mobil: " + mobil.getName()); // memanggil getter
    }
}
