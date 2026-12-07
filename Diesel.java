package vehicle;

public class Diesel implements Fuel {

    String name;
    int price;
    int quantity;

    public Diesel() {
        name = "Diesel";
        price = 95;
        quantity = 0;
    }

    public Diesel(int price, int quantity) {
        this.name = "Diesel";
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public void fuelName() {
        System.out.println("Fuel: Diesel");
    }

    public void show() {
        System.out.println("Fuel: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    @Override
    public String toString() {
        return "Diesel [Price=" + price + ", Quantity=" + quantity + "]";
    }
}
