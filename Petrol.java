package vehicle;

public class Petrol implements Fuel {

    String name;
    int price;
    int quantity;

    public Petrol() {
        name = "Petrol";
        price = 105;
        quantity = 0;
    }

    public Petrol(int price, int quantity) {
        this.name = "Petrol";
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public void fuelName() {
        System.out.println("Fuel: Petrol");
    }

    public void show() {
        System.out.println("Fuel: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    @Override
    public String toString() {
        return "Petrol [Price=" + price + ", Quantity=" + quantity + "]";
    }
}
