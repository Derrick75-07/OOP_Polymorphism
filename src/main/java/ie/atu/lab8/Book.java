package ie.atu.lab8;

public class Book extends Product {
    private final String author;

    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return super.toString() + " | Author: " + getAuthor();
    }

    @Override
    public double calculatePrice() {
        return getPrice() * 0.90;
    }
}
