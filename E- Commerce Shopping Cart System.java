import java.util.ArrayList;
import java.util.Scanner;

class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

class Product {
    String name;
    int price;
    int quantity;

    Product(String name, int price) {
        this.name = name;
        this.price = price;
        this.quantity = 1;
    }

    int getTotalPrice() {
        return price * quantity;
    }
}

class ShoppingCart {
    static ArrayList<User> users = new ArrayList<>();
    static ArrayList<Product> cart = new ArrayList<>();
    static String loggedInUser = null;
    static double discount = 0.1;
    static double tax = 0.05;

    static boolean registerUser(String username, String password) {
        for (User user : users) {
            if (user.username.equals(username)) {
                System.out.println("Error: Username already exists!");
                return false;
            }
        }

        if (username.isEmpty() || password.isEmpty()) {
            System.out.println("Error: Username and password cannot be empty!");
            return false;
        }

        users.add(new User(username, password));
        System.out.println("Success: User registered! You can now login.");
        return true;
    }

    static boolean loginUser(String username, String password) {
        for (User user : users) {
            if (user.username.equals(username) && user.password.equals(password)) {
                loggedInUser = username;
                System.out.println("Success: Welcome " + username + "!");
                return true;
            }
        }
        System.out.println("Error: Invalid username or password!");
        return false;
    }

    static void authenticationMenu() {
        @SuppressWarnings("resource")
        Scanner sc = new Scanner(System.in);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("E-COMMERCE SHOPPING CART SYSTEM");
        System.out.println("=".repeat(50));
        while (loggedInUser == null) {
            System.out.println("\n1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter username: ");
                    String loginUsername = sc.nextLine();
                    System.out.print("Enter password: ");
                    String loginPassword = sc.nextLine();
                    loginUser(loginUsername, loginPassword);
                    break;

                case 2:
                    System.out.print("Enter new username: ");
                    String regUsername = sc.nextLine();
                    System.out.print("Enter password: ");
                    String regPassword = sc.nextLine();
                    registerUser(regUsername, regPassword);
                    break;

                case 3:
                    System.out.println("Thank you!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid option!");
            }
        }
    }

    static void addProduct(String name, int price) {
        for (Product product : cart) {
            if (product.name.equals(name)) {
                product.quantity++;
                System.out.println(name + " quantity increased to " + product.quantity);
                return;
            }
        }
        cart.add(new Product(name, price));
        System.out.println(name + " added to cart!");
    }

    static void increaseQuantity(int index) {
        if (index >= 0 && index < cart.size()) {
            cart.get(index).quantity++;
            System.out.println(cart.get(index).name + " quantity increased to " + cart.get(index).quantity);
        } else {
            System.out.println("Invalid index!");
        }
    }

    static void decreaseQuantity(int index) {
        if (index >= 0 && index < cart.size()) {
            if (cart.get(index).quantity > 1) {
                cart.get(index).quantity--;
                System.out.println(cart.get(index).name + " quantity decreased to " + cart.get(index).quantity);
            } else {
                System.out.println("Cannot decrease below 1. Use remove to delete the product.");
            }
        } else {
            System.out.println("Invalid index!");
        }
    }

    static void removeProduct(int index) {
        if (index >= 0 && index < cart.size()) {
            System.out.println(cart.get(index).name + " removed!");
            cart.remove(index);
        } else {
            System.out.println("Invalid index!");
        }
    }

    static void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }

        System.out.println("\n--- Your Cart ---");
        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            System.out.println(i + ". " + p.name + " - Rs." + p.price + " x " + p.quantity + " = Rs." + p.getTotalPrice());
        }
        System.out.println("Subtotal: Rs." + getSubtotal());
    }

    static int getSubtotal() {
        int subtotal = 0;
        for (Product product : cart) {
            subtotal += product.getTotalPrice();
        }
        return subtotal;
    }

    static double calculateDiscount() {
        return getSubtotal() * discount;
    }

    static double getTaxableAmount() {
        return getSubtotal() - calculateDiscount();
    }

    static double calculateTax() {
        return getTaxableAmount() * tax;
    }

    static double getFinalTotal() {
        return getTaxableAmount() + calculateTax();
    }

    static void generateBill() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty! Cannot checkout.");
            return;
        }

        System.out.println("\n========== FINAL BILL SUMMARY ==========");
        System.out.println("\nItems:");
        for (int i = 0; i < cart.size(); i++) {
            Product p = cart.get(i);
            System.out.println((i + 1) + ". " + p.name + " - Rs." + p.price + " x " + p.quantity + " = Rs." + p.getTotalPrice());
        }

        System.out.println("\n----- Bill Calculation -----");
        System.out.println("Subtotal:          Rs." + String.format("%.2f", (double)getSubtotal()));
        System.out.println("Discount (10%):    Rs." + String.format("%.2f", calculateDiscount()));
        System.out.println("After Discount:    Rs." + String.format("%.2f", getTaxableAmount()));
        System.out.println("Tax (5%):          Rs." + String.format("%.2f", calculateTax()));
        System.out.println("========================================");
        System.out.println("FINAL TOTAL:       Rs." + String.format("%.2f", getFinalTotal()));
        System.out.println("========================================");

        cart.clear();
        System.out.println("\nThank you for shopping! Your bill has been generated.");
    }

    public static void main(String[] args) {
        authenticationMenu();
        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nLogged in as: " + loggedInUser);
                System.out.println("\n1. Add Product");
                System.out.println("2. Remove Product");
                System.out.println("3. Increase Quantity");
                System.out.println("4. Decrease Quantity");
                System.out.println("5. View Cart");
                System.out.println("6. Checkout & Generate Bill");
                System.out.println("7. Logout");
                System.out.println("8. Exit");
                System.out.print("Choose option: ");

                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.println("Select Product:");
                        System.out.println("1. Phone - Rs.10000");
                        System.out.println("2. Laptop - Rs.50000");
                        System.out.println("3. Headphones - Rs.2000");

                        int p = sc.nextInt();
                        if (p == 1) addProduct("Phone", 10000);
                        else if (p == 2) addProduct("Laptop", 50000);
                        else if (p == 3) addProduct("Headphones", 2000);
                        else System.out.println("Invalid choice!");

                        break;

                    case 2:
                        displayCart();
                        System.out.print("Enter index to remove: ");
                        int removeIndex = sc.nextInt();
                        removeProduct(removeIndex);
                        break;
                    case 3:
                        displayCart();
                        System.out.print("Enter index to increase quantity: ");
                        int increaseIndex = sc.nextInt();
                        increaseQuantity(increaseIndex);
                        break;
                    case 4:
                        displayCart();
                        System.out.print("Enter index to decrease quantity: ");
                        int decreaseIndex = sc.nextInt();
                        decreaseQuantity(decreaseIndex);
                        break;
                    case 5:
                        displayCart();
                        break;
                    case 6:
                        generateBill();
                        break;
                    case 7:
                        loggedInUser = null;
                        cart.clear();
                        System.out.println("Logged out successfully!");
                        authenticationMenu();
                        break;
                    case 8:
                        System.out.println("Thank you!");
                        return;

                    default:
                        System.out.println("Invalid option!");
                }
            }
        }
    }
}