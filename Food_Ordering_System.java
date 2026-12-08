import java.util.Scanner;

public class Food_Ordering_System {
    static Scanner input = new Scanner(System.in);

    static Product[] menu = {
        new Dessert(1, "Matcha Doughnut", 85, 10),
        new Dessert(2, "Cookies & Cream", 90, 10),
        new Drink(3, "Dino Milo", 75, 12),
        new Drink(4, "Dark Choco Overload", 90, 10),
        new Meal(5, "Fried Rice", 30, 15),
        new Meal(6, "Crispy Chicken", 65, 12),
        new Meal(7, "Siomai", 20, 20),
        new Dessert(8, "Fruit Salad", 60, 12),
        new Meal(9, "Ginaling", 80, 10)
    };

    public static void main(String[] args) {
        Order order = new Order(menu.length);

        while (true) {
            System.out.println("\n CRUMB & CLOUD");

            for (Product product : menu) {
                product.show();
            }

            System.out.println("0. Checkout");
            int choice = readNumber("Choose an item: ");

            if (choice == 0) {
                break;
            }

            if (choice < 1 || choice > menu.length) {
                System.out.println("Invalid menu number.");
                continue;
            }

            Product selected = menu[choice - 1];
            int quantity = readNumber("Enter quantity: ");

            if (quantity <= 0 || quantity > selected.getStock()) {
                System.out.println("Invalid quantity or not enough stock.");
            } else {
                order.add(selected, quantity);
                System.out.println("Item added!");
            }
        }

        order.printReceipt();
        input.close();
    }

    static int readNumber(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}

abstract class Product {
    private int id;
    private String name;
    private double price;
    private int stock;

    Product(int id, String name, double price, int stock) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    int getId() {
        return id;
    }

    String getName() {
        return name;
    }

    double getPrice() {
        return price;
    }

    int getStock() {
        return stock;
    }

    void reduceStock(int quantity) {
        stock -= quantity;
    }

    abstract void show();
}

class Dessert extends Product {
    Dessert(int id, String name, double price, int stock) {
        super(id, name, price, stock);
    }

    @Override
    void show() {
        System.out.println(getId() + ". [Dessert] " + getName()
                + " - PHP " + getPrice() + " | Stock: " + getStock());
    }
}

class Drink extends Product {
    Drink(int id, String name, double price, int stock) {
        super(id, name, price, stock);
    }

    @Override
    void show() {
        System.out.println(getId() + ". [Drink] " + getName()
                + " - PHP " + getPrice() + " | Stock: " + getStock());
    }
}

class Meal extends Product {
    Meal(int id, String name, double price, int stock) {
        super(id, name, price, stock);
    }

    @Override
    void show() {
        System.out.println(getId() + ". [Meal] " + getName()
                + " - PHP " + getPrice() + " | Stock: " + getStock());
    }
}

interface Orderable {
    double getTotal();
}

class Order implements Orderable {
    private Product[] items;
    private int[] quantities;
    private int count;

    Order(int size) {
        items = new Product[size];
        quantities = new int[size];
        count = 0;
    }

    void add(Product product, int quantity) {
        int position = -1;

        for (int i = 0; i < count; i++) {
            if (items[i].getId() == product.getId()) {
                position = i;
                break;
            }
        }

        if (position == -1) {
            position = count;
            items[count] = product;
            quantities[count] = 0;
            count++;
        }

        quantities[position] += quantity;
        product.reduceStock(quantity);
    }

    @Override
    public double getTotal() {
        double total = 0;

        for (int i = 0; i < count; i++) {
            total += items[i].getPrice() * quantities[i];
        }

        return total;
    }

    void printReceipt() {
        System.out.println("\n=== RECEIPT ===");

        for (int i = 0; i < count; i++) {
            System.out.println(items[i].getName() + " x "
                    + quantities[i] + " = PHP "
                    + (items[i].getPrice() * quantities[i]));
        }

        System.out.println("Total: PHP " + getTotal());
    }
}
