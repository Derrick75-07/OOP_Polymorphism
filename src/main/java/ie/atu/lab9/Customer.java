package ie.atu.lab9;

public class Customer implements Printable {
    private final String name;
    private final String email;

    public Customer(String name, String email) {
        this.name = name;
        this.email = email;
    }

    @Override
    public String getDisplayText() {
        return "Customer: " + name + " | Email: " + email;
    }
}
