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
        boolean hasItems = false;
        boolean running = true;

        while (running) {
            System.out.println("\n===== CRUMB & CLOUD =====");
            System.out.println("1. View menu and add an item");
            System.out.println("2. Checkout");
            System.out.println("3. Exit");

            int choice = readNumber("Choose an option: ");

            switch (choice) {
                case 1:
                    hasItems = showMenuAndAddItem(order, hasItems);
                    break;

                case 2:
                    if (!hasItems) {
                        System.out.println(
                            "Error: You haven't added any items. Add an item before checkout."
                        );
                    } else {
                        order.printReceipt();
                        running = false;
                    }
                    break;

                case 3:
                    System.out.println("Thank you for visiting CRUMB & CLOUD!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Choose 1, 2, or 3.");
            }
        }

        input.close();
    }

    static boolean showMenuAndAddItem(Order order, boolean hasItems) {
        System.out.println("\n===== MENU =====");

        for (Product product : menu) {
            product.show();
        }

        System.out.println("0. Return to main menu");
        int choice = readNumber("Choose an item: ");

        if (choice == 0) {
            return hasItems;
        }

        if (choice < 1 || choice > menu.length) {
            System.out.println("Invalid menu number.");
            return hasItems;
        }

        Product selected = menu[choice - 1];
        int quantity = readNumber("Enter quantity: ");

        if (quantity <= 0 || quantity > selected.getStock()) {
            System.out.println("Invalid quantity or not enough stock.");
            return hasItems;
        }

        order.add(selected, quantity);
        System.out.println("Item added!");

        return true;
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
