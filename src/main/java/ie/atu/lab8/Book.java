package ie.atu.lab8;

public class Book extends Product {
    private String author;

    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return super.toString() + " | Author: " + author;
    }

    @Override
    public double calculatePrice() {
        return getPrice() * 0.90;
    }
}
