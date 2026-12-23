package ie.atu.lab8;

public class Product {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double calculatePrice() {
        return price;
    }

    @Override
    public String toString() {
        return getName() + " | Base price: " + price;
    }
}
