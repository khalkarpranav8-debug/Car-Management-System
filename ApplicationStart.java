package vehicle;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class ApplicationStart {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Array Size 10
        Car[] cars = new Car[10];

        // Five Default Cars
        cars[0] = new Car("Tata", "Nexon", 101, 1200000, new Petrol());
        cars[1] = new Car("Honda", "City", 102, 1500000, new Diesel());
        cars[2] = new Car("Maruti", "Swift", 103, 800000, new Petrol());
        cars[3] = new Car("Hyundai", "Creta", 104, 1400000, new Diesel());
        cars[4] = new Car("Mahindra", "Thar", 105, 1800000, new Diesel());

        int count = 5;
        int choice;

        do {
            System.out.println("\n===== CAR MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Car");
            System.out.println("2. Search Car");
            System.out.println("3. Delete Car");
            System.out.println("4. Update Car");
            System.out.println("5. Show All Cars");
            System.out.println("6. Price Ascending");
            System.out.println("7. Price Descending");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1: // ADD CAR
                if (count == cars.length) {
                    System.out.println("Storage Full!");
                    break;
                }

                System.out.println("Select Fuel:");
                System.out.println("1. Petrol");
                System.out.println("2. Diesel");
                System.out.println("3. CNG");

                int f = sc.nextInt();
                Fuel fuel = null;

                switch (f) {
                case 1:
                    fuel = new Petrol();
                    break;
                case 2:
                    fuel = new Diesel();
                    break;
                case 3:
                    fuel = new Cng();
                    break;
                default:
                    System.out.println("Invalid Fuel!");
                    break;
                }

                if (fuel == null) {
                    break;
                }

                Car car = new Car();
                car.fuel = fuel;
                car.accept(sc);
                cars[count] = car;
                count++;

                System.out.println("Car Added Successfully!");
                break;

            case 2: // SEARCH CAR
                System.out.print("Enter Vehicle Number: ");
                int search = sc.nextInt();
                boolean found = false;

                for (int i = 0; i < count; i++) {
                    if (cars[i].vehicleNumber == search) {
                        System.out.println(cars[i]);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Car Not Found!");
                }
                break;

            case 3: // DELETE CAR
                System.out.print("Enter Vehicle Number: ");
                int delete = sc.nextInt();
                boolean deleted = false;

                for (int i = 0; i < count; i++) {
                    if (cars[i].vehicleNumber == delete) {
                        for (int j = i; j < count - 1; j++) {
                            cars[j] = cars[j + 1];
                        }

                        cars[count - 1] = null;
                        count--;
                        deleted = true;

                        System.out.println("Car Deleted Successfully!");
                        break;
                    }
                }

                if (!deleted) {
                    System.out.println("Car Not Found!");
                }
                break;

            case 4: // UPDATE CAR
                System.out.print("Enter Vehicle Number: ");
                int update = sc.nextInt();
                boolean updated = false;

                for (int i = 0; i < count; i++) {
                    if (cars[i].vehicleNumber == update) {
                        System.out.println("Enter Updated Details:");
                        cars[i].accept(sc);
                        updated = true;

                        System.out.println("Car Updated Successfully!");
                        break;
                    }
                }

                if (!updated) {
                    System.out.println("Car Not Found!");
                }
                break;

            case 5: // SHOW ALL CARS USING ITERABLE AND ITERATOR
                if (count == 0) {
                    System.out.println("No Cars Available!");
                } else {
                    ArrayList<Car> allCars = new ArrayList<Car>();

                    for (int i = 0; i < count; i++) {
                        allCars.add(cars[i]);
                    }

                    Iterable<Car> data = allCars;
                    Iterator<Car> itr = data.iterator();

                    System.out.println("===== ALL CARS =====");

                    while (itr.hasNext()) {
                        Car c = itr.next();
                        System.out.println(c);
                    }
                }
                break;

            case 6: // PRICE ASCENDING
                ArrayList<Car> ascendingList = new ArrayList<Car>();

                for (int i = 0; i < count; i++) {
                    ascendingList.add(cars[i]);
                }

                Collections.sort(ascendingList, new Comparator<Car>() {
                    @Override
                    public int compare(Car c1, Car c2) {
                        return Double.compare(c1.price, c2.price);
                    }
                });

                Iterable<Car> ascendingData = ascendingList;
                Iterator<Car> itr1 = ascendingData.iterator();

                System.out.println("===== PRICE ASCENDING =====");

                while (itr1.hasNext()) {
                    Car c = itr1.next();
                    System.out.println(c);
                }
                break;

            case 7: // PRICE DESCENDING
                ArrayList<Car> descendingList = new ArrayList<Car>();

                for (int i = 0; i < count; i++) {
                    descendingList.add(cars[i]);
                }

                Collections.sort(descendingList, new Comparator<Car>() {
                    @Override
                    public int compare(Car c1, Car c2) {
                        return Double.compare(c2.price, c1.price);
                    }
                });

                Iterable<Car> descendingData = descendingList;
                Iterator<Car> itr2 = descendingData.iterator();

                System.out.println("===== PRICE DESCENDING =====");

                while (itr2.hasNext()) {
                    Car c = itr2.next();
                    System.out.println(c);
                }
                break;

            case 8:
                System.out.println("Thank You so much!");
                break;

            default:
                System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}
