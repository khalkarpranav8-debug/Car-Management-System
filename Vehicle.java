package vehicle;

import java.util.Scanner;

public abstract class Vehicle {

    String brand;
    String model;
    int vehicleNumber;

    public Vehicle() {
        brand = "Unknown";
        model = "Unknown";
        vehicleNumber = 0;
    }

    public Vehicle(String brand, String model, int vehicleNumber) {
        this.brand = brand;
        this.model = model;
        this.vehicleNumber = vehicleNumber;
    }

    public abstract void accept(Scanner sc);
}
