/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week7;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Arrays;

/**
 *
 * @author W0308
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        System.out.println("Array 2d int: ");
        int[][] arrayInt = {
            {1,2,3,4,5},
            {11,12,13,14,15}
        };
        
        System.out.println("data baris ke-0 kolom ke-0 " + arrayInt[0][0]);
        System.out.println("data baris ke-0 kolom ke-1 " + arrayInt[0][1]);
        System.out.println("data baris ke-0 kolom ke-2 " + arrayInt[0][2]);
        System.out.println("data baris ke-1 kolom ke-0 " + arrayInt[1][0]);
        System.out.println("data baris ke-1 kolom ke-1 " + arrayInt[1][1]);
        System.out.println("data baris ke-1 kolom ke-2 " + arrayInt[1][2]);
        
        System.out.println("");
        System.out.println("");
        
        System.out.println("Array Double: ");
        double[][] arrayDouble = new double[2][5];
        arrayDouble[0][0] = 28.5;
        arrayDouble[0][1] = 25.5;
        arrayDouble[1][0] = 26.5;
        arrayDouble[1][1] = 27.5;
        
        for(int baris = 0; baris < arrayDouble.length; baris++) {
            for(int kolom = 0; kolom < arrayDouble[baris].length; kolom++) {
                System.out.println("Data baris ke - " + baris + " kolom ke - "+ kolom + " "+ arrayDouble[baris][kolom]);
            }
        }
        
        System.out.println("");
        
        System.out.println("Array String: ");
        String[][] arrayString = new String[2][5];
        arrayString[0][0] = "Nurkalam";
        arrayString[1][1] = "Rafli";
        for(int i = 0; i < arrayString.length; i++) {
            for(int j = 0; j < arrayString[i].length; j ++) {
                System.out.println("Data baris ke - " + i + " kolom ke - "+ j + " "+ arrayString[i][j]);
            }
        }
        
        System.out.println("");
        System.out.println("Array Object: ");
        Car[][] arrayCar = {
            {
            new Car("Toyota", "Fortuner", 2020),
            new Car("Honda", "Suzuki", 2000),
            new Car ("Ford", "Americaya", 2010)
            },
            {
            new Car("nissan", "a8sxc", 2003),
            new Car("suzuki", "ertiga", 2016),
            new Car ("mitsubishi", "granf;300", 1999)
            }
        };
        
        for (Car[] Cars : arrayCar) {
            for(Car Car: Cars) {
             System.out.println("Merek: " + Car.merek + "| Tipe: " + Car.tipe + "| Tahun: " + String.valueOf(Car.tahun));   
            }
            
        }
        
        System.out.println("");
        System.out.println("Array List: ");
        ArrayList<ArrayList<String>> fruits2d = new ArrayList<>();
        fruits2d.add(new ArrayList<>(Arrays.asList("apple", "banana", "cherry")));
        fruits2d.add(new ArrayList<>(Arrays.asList("mango", "durian", "papaya")));
        
        for(ArrayList<String> fruits : fruits2d) {
            for(String fruit : fruits) {
                System.out.println("Buah " + fruit);
            }
        }
        
        System.out.println("");
        System.out.println("Array LinkedList");
        
        LinkedList<LinkedList<Integer>> numbers2d = new LinkedList<>();
        numbers2d.add(new LinkedList<>(Arrays.asList(10,20,30)));
        numbers2d.add(new LinkedList<>(Arrays.asList(100,200,300)));
        
        for (LinkedList<Integer> numbers : numbers2d) {
            for(Integer number: numbers) {
                System.out.println("Data: " + number);
            }
        }
        
        System.out.println("");
        System.out.println("Array List object: ");
        ArrayList<ArrayList<Car>> arrayListCars2d = new ArrayList<>();
        arrayListCars2d.add(new ArrayList<>(Arrays.asList(
            new Car("Toyota", "Fortuner", 2020),
            new Car("Toyota", "Agya", 2000),
            new Car ("Toyota", "Avanza", 2010)
        )));
        arrayListCars2d.add(new ArrayList<>(Arrays.asList(
            new Car("Suzuki", "spresso", 2020),
            new Car("Suzuki", "Sl7", 2000),
            new Car ("Suzuki", "jimny", 2010)
        )));
        
        for(ArrayList<Car> cars: arrayListCars2d) {
            for(Car car : cars) {
                car.display();
            }
        }
        
        
        System.out.println("");
        System.out.println("Array LinkedList object: ");
        LinkedList<LinkedList<Car>> arrayLinkedMobils2d = new LinkedList<>();
        arrayLinkedMobils2d.add(new LinkedList<>(
           Arrays.asList(
            new Car ("Honda", "Brio", 2010),
            new Car ("Honda", "hrv", 2010),
            new Car ("Honda", "civic", 2010)
           )
        ));
        arrayLinkedMobils2d.add(new LinkedList<>(
           Arrays.asList(
            new Car("Suzuki", "spresso", 2020),
            new Car("Suzuki", "Sl7", 2000),
            new Car ("Suzuki", "jimny", 2010)
           )
        ));
        
        for(LinkedList<Car> mobils: arrayLinkedMobils2d) {
            for(Car mobil : mobils) {
                mobil.display();
            }
        }
        
        System.out.println("");
    }
    
}
