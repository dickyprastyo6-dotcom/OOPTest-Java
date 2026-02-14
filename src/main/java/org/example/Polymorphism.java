package org.example;

public class Polymorphism extends BaseModel {
    @Override // untuk mengoveride methode dari parent class
    public  void berjalan() {
        System.out.println(" Mobil ini berjalan dari Sub Class ");

    }

    //contoh method Overloading dengan tipe date berbeda
    public  static int pertambahan(int a, int b) {
        return a + b;
    }

    public  static  double pertambahan(double a, double b){
        return  a + b;
    }

    public static  void main(String[] arg) {
        Polymorphism mobil = new Polymorphism(); //Object
        mobil.berjalan();

        //Method Overloading
        System.out.println(pertambahan( 54,9)); //memanggil method pertamabahan dengan parameter
        System.out.printf("%.1f%n", pertambahan(200.1,10.1));

    }
}
