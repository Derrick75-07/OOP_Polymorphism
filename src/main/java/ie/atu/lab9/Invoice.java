package ie.atu.lab9;

public class Invoice implements Printable, Identifiable {
    private final String invoiceNumber;
    private final double total;

    public Invoice(String invoiceNumber, double total) {
        this.invoiceNumber = invoiceNumber;
        this.total = total;
    }

    @Override
    public String getDisplayText() {
        return "Invoice: " + invoiceNumber + " | Total: " + total;
    }

    @Override
    public String getId() {
        return invoiceNumber;
    }
}
