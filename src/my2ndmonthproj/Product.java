package my2ndmonthproj;

public class Product {
    private final String name;
    private final double price;
    private final String type;

    public Product(String name, double price, String type) {
        this.name = name;
        this.price = price;
        this.type = type; }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return " | " + "Name: " + name + " | " + "Price: " + price + " | " + "type: " + type;
    }
    }