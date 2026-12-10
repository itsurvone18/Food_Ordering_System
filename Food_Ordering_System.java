import java.util.Scanner;

public class Food_Ordering_System {
    static Scanner input = new Scanner(System.in);

    static Product[] menu = {
    

        new Dessert(1, "Matcha Doughnut", 85, 10),
        new Dessert(2, "Cookies & Cream", 90, 10),
        new Dessert(3, "Fruit Salad", 60, 12),
        new Drink(4, "Dark Choco Overload", 90, 10),
        new Drink(5, "Dino Milo", 75, 12),
        new Meal(6, "Fried Rice", 30, 15),
        new Meal(7, "Crispy Chicken", 65, 12),
        new Meal(8, "Siomai", 20, 20),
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
