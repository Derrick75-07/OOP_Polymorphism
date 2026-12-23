package ie.atu.lab9;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Printable> items = new ArrayList<>();

        items.add(new Book("Java Programming", 45.00, "John Smith"));
        items.add(new Invoice("INV-1001", 75.0));
        items.add(new Book("OOP Explained", 30.00, "Jane Murphy"));
        items.add(new Customer("Alex Murphy", "alex@example.com"));

        DisplayService service = new DisplayService();
        service.displayAll(items);

        // Optional extension: an Identifiable reference to an Invoice.
        Identifiable identifiable = new Invoice("INV-1002", 120.0);
        System.out.println("Invoice ID: " + identifiable.getId());
    }
}
