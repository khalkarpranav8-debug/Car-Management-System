package vehicle;

public class Cng implements Fuel {

    String name;
    int price;
    int quantity;

    public Cng() {
        name = "CNG";
        price = 86;
        quantity = 0;
    }

    public Cng(int price, int quantity) {
        this.name = "CNG";
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public void fuelName() {
        System.out.println("Fuel: CNG");
    }

    public void show() {
        System.out.println("Fuel: " + name);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    @Override
    public String toString() {
        return "CNG [Price=" + price + ", Quantity=" + quantity + "]";
    }
}
