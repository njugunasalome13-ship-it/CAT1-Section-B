CT100/G/22585/24 Njuguna Salome Wambui
class Vehicle{
    String brand;
    String model;
    int year;
    // constructor
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }
   void displayDetails() {
        system.out.println("Brand: " + brand);
        system.out.println("Model: " + model);
        system.out.println("Year: " + year);
    }
    class Car extends Vehicle{
       String fuelType;
        public Car(String brand, String model, int year, String fuelType) {
            super(brand, model, year);// calling the constructor of Vehicle
            this.fuelType = fuelType;
        }
        @Override
        void displayCarDetails() {
            displayDetails();
            system.out.println("Fuel Type: " + fuelType);
        }
    }
    //Main class to test the Vehicle and Car classes
        public class Main {}
        public static void main(String[] args) {
            Car myCar = new Car("Toyota", "Camry", 2023, "Gasoline");
            myCar.displayCarDetails();
        }
    }

import java.util.*;
import java.util.Scanner;
