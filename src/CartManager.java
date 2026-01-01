import java.util.Scanner;

public class CartManager {

    private static void toggleItem(CartItem item) {
        if (item.isAddedToCart()) {
            item.removeFromCart();
            System.out.println(item.getName() + " removed from cart");
        } else {
            item.addToCart();
            System.out.println(item.getName() + " added to cart");
        }
    }

    private static void changeQuantity(Scanner sc, CartItem e, CartItem m, CartItem n, boolean inc) {
        System.out.print("Select item (1-Egg, 2-Milk, 3-Noodles): ");
        int c = sc.nextInt();

        CartItem item = (c == 1) ? e : (c == 2) ? m : n;

        if (!item.isAddedToCart()) {
            System.out.println("Item not in cart!");
            return;
        }

        if (inc) {
            item.incrementQuantity();
        } else {
            item.decrementQuantity();
        }
    }

    private static void printCart(CartItem... items) {
        System.out.println("\n--- Cart Items ---");
        for (CartItem item : items) {
            if (item.isAddedToCart()) {
                System.out.println(item.getName() +
                        " | Qty: " + item.getQuantity() +
                        " | Price: " + item.getTotalPrice());
            }
        }
    }

    private static void printTotal(CartItem... items) {
        double total = 0;
        for (CartItem item : items) {
            if (item.isAddedToCart()) {
                total += item.getTotalPrice();
            }
        }
        System.out.println("Total Payable Amount: " + total);
    }

    public static void main(String[] args) {

        CartItem egg = new CartItem("Egg", 10);
        CartItem milk = new CartItem("Milk", 20);
        CartItem noodles = new CartItem("Noodles", 30);

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- E-Commerce Shopping Cart ---");
            System.out.println("1. Add/Remove Egg (Price 10)");
            System.out.println("2. Add/Remove Milk (Price 20)");
            System.out.println("3. Add/Remove Noodles (Price 30)");
            System.out.println("5. Increment Quantity");
            System.out.println("6. Decrement Quantity");
            System.out.println("7. Print Cart");
            System.out.println("8. Total Payable");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1 -> toggleItem(egg);
                case 2 -> toggleItem(milk);
                case 3 -> toggleItem(noodles);
                case 5 -> changeQuantity(sc, egg, milk, noodles, true);
                case 6 -> changeQuantity(sc, egg, milk, noodles, false);
                case 7 -> printCart(egg, milk, noodles);
                case 8 -> printTotal(egg, milk, noodles);
                case 0 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid Choose option!");
            }

        } while (choice != 0);

        sc.close();
    }
}
