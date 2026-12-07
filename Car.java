package vehicle;

import java.util.Scanner;

public class Car extends Vehicle {

    double price;
    Fuel fuel;

    public Car() {
        super();
        price = 0;
        fuel = new Petrol();
    }

    public Car(String brand, String model, int vehicleNumber,
               double price, Fuel fuel) {
        super(brand, model, vehicleNumber);
        this.price = price;
        this.fuel = fuel;
    }

    @Override
    public void accept(Scanner sc) {
        System.out.print("Enter Brand: ");
        brand = sc.next();

        System.out.print("Enter Model: ");
        model = sc.next();

        System.out.print("Enter Vehicle Number: ");
        vehicleNumber = sc.nextInt();

        System.out.print("Enter Price: ");
        price = sc.nextDouble();
    }

    public void show() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Price: " + price);
        System.out.println("Fuel: " + fuel);
    }

    @Override
    public String toString() {
        return "Car [Brand=" + brand
                + ", Model=" + model
                + ", Vehicle Number=" + vehicleNumber
                + ", Price=" + price
                + ", Fuel=" + fuel + "]";
    }
}
