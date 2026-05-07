/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package week7;

/**
 *
 * @author W0308
 */
public class Car {
    String merek;
    String tipe;
    int tahun;
    
    Car(String merk, String tipe, int tahun) {
        this.merek = merk;
        this.tipe = tipe;
        this.tahun = tahun;
    }
    
    void display() {
        System.out.println(merek + " " + tipe + " " + tahun);
    }
}
