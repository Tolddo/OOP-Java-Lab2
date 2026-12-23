package lab2;

public class Product {
    private String name;
    private int price;
    private int quantity;

    public Product(String name, int price, int quantity) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public boolean take(int count) {
        if (count <= 0 || count > quantity) {
            return false;
        }
        quantity -= count;
        return true;
    }

    public void printInfo() {
        System.out.println(name + " - " + price + " руб., " + quantity + " шт.");
    }
}
