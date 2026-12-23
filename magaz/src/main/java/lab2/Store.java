package lab2;

public class Store {
    private Product[] products;

    public Store(Product[] products) {
        this.products = products;
    }

    public void printInfo() {
        for (Product p : products) {
            p.printInfo();
        }
    }

    private Product takeProduct(String name, int count) {
        for (Product p : products) {
            if (p.getName().equals(name)) {
                if (p.take(count)) {
                    return p;
                }
                System.out.println("Недопустимое количество: " + name + ", " + count + " шт.");
                return null;
            }
        }
        System.out.println("Товар не найден: " + name);
        return null;
    }

    public void buy(String name, int count) {
        Product p = takeProduct(name, count);
        if (p != null) {
            System.out.println("Покупка: " + name + ", " + count + " шт.");
            System.out.println("К оплате: " + p.getPrice() * count + " руб.");
        }
    }

    public void writeOff(String name, int count) {
        if (takeProduct(name, count) != null) {
            System.out.println("Списано: " + name + ", " + count + " шт.");
        }
    }

    public static void main(String[] args) {
        Product[] goods = {
            new Product("Хлеб", 45, 10),
            new Product("Молоко", 90, 8)
        };
        Store store = new Store(goods);

        System.out.println("Товары в магазине:");
        store.printInfo();
        store.buy("Хлеб", 2);
        store.writeOff("Молоко", 1);
        System.out.println("Остаток товаров:");
        store.printInfo();
    }
}
