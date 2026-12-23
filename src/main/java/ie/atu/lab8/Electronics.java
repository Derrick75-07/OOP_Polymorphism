package ie.atu.lab8;

public class Electronics extends Product {
    private final int warrantyMonths;

    public Electronics(String name, double price, int warrantyMonths) {
        super(name, price);
        this.warrantyMonths = warrantyMonths;
    }

    public int getWarrantyMonths() {
        return warrantyMonths;
    }

    @Override
    public String toString() {
        return super.toString() + " | Warranty: " + getWarrantyMonths() + " months";
    }

    @Override
    public double calculatePrice() {
        return getPrice() * 0.95;
    }
}
