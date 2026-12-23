package ie.atu.lab8;

public class Main {
    public static void main(String[] args) {
        ProductService service = new ProductService();

        service.addProduct(new Book("Java Programming", 45.00, "John Smith"));
        service.addProduct(new Software("Video Editor", 80.00, "Annual"));
        service.addProduct(new Product("Notebook", 10.00));
        service.addProduct(new Electronics("Headphones", 100.00, 24));
        service.addProduct(new Electronics("Keyboard", 60.00, 12));

        service.displayProducts();
        System.out.printf("Total: %.2f%n", service.calculateTotal());
    }
}
