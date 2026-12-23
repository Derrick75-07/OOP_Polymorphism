package ie.atu.lab9;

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

    @SuppressWarnings("unused")
    public double calculatePrice() {
        return price;
    }

    @Override
    public String toString() {
        return getName() + " | Base price: " + price;
    }
}
