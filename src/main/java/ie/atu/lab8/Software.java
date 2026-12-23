package ie.atu.lab8;

public class Software extends Product {
    private String licenceType;

    public Software(String name, double price, String licenceType) {
        super(name, price);
        this.licenceType = licenceType;
    }

    public String getLicenceType() {
        return licenceType;
    }

    @Override
    public String toString() {
        return super.toString() + " | Licence: " + licenceType;
    }

    @Override
    public double calculatePrice() {
        return getPrice() * 0.80;
    }
}
