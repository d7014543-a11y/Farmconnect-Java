package farmconnect;

import java.util.Scanner;
public class FarmConnect {
    static Scanner scanner = new Scanner(System.in);

    static ProductManager productManager = new ProductManager();

    static OrderManager orderManager = new OrderManager();

    public static void main(String[] args) {

        addSampleProducts();

        while (true) {

            System.out.println("\n======================================");
            System.out.println("          FARMCONNECT SYSTEM");
            System.out.println("======================================");
            System.out.println("1. Farmer");
            System.out.println("2. Buyer");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    farmerMenu();
                    break;

                case 2:
                    buyerMenu();
                    break;

                case 3:
                    System.out.println("Thank you for using FarmConnect!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // =========================================
    // SAMPLE PRODUCTS
    // =========================================

    public static void addSampleProducts() {

        productManager.addProduct(new Product("P101", "Tomato", 40, 50));

        productManager.addProduct(new Product("P102", "Potato", 30, 100));

        productManager.addProduct(new Product("P103", "Onion", 45, 75));

        productManager.addProduct(new Product("P104", "Carrot", 60, 40));
    }

    // =========================================
    // FARMER MENU
    // =========================================

    public static void farmerMenu() {

        Farmer farmer =
                new Farmer("F001", "Ravi");

        System.out.println("\nWelcome " + farmer.getName());

        farmer.displayRole();

        while (true) {

            System.out.println("\n========== FARMER MENU ==========");
            System.out.println("1. Add Product");
            System.out.println("2. Update Product");
            System.out.println("3. Delete Product");
            System.out.println("4. View Products");
            System.out.println("5. View Orders");
            System.out.println("6. Update Order");
            System.out.println("7. Back");
            System.out.print("Enter choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    updateProduct();
                    break;

                case 3:
                    deleteProduct();
                    break;

                case 4:
                    productManager.viewProducts();
                    break;

                case 5:
                    orderManager.viewAllOrders();
                    break;

                case 6:
                    updateOrder();
                    break;

                case 7:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // =========================================
    // BUYER MENU
    // =========================================

    public static void buyerMenu() {

        Buyer buyer = new Buyer("B001", "Arun");

        System.out.println("\nWelcome " + buyer.getName());

        buyer.displayRole();

        while (true) {

            System.out.println("\n========== BUYER MENU ==========");
            System.out.println("1. View Products");
            System.out.println("2. Search Product");
            System.out.println("3. Sort Products by Price");
            System.out.println("4. Place Order");
            System.out.println("5. View Order History");
            System.out.println("6. Back");
            System.out.print("Enter choice: ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    productManager.viewProducts();
                    break;

                case 2:
                    searchProduct();
                    break;

                case 3:
                    productManager.sortProductsByPrice();
                    productManager.viewProducts();
                    break;

                case 4:
                    placeOrder(buyer.getId());
                    break;

                case 5:
                    orderManager.viewBuyerOrders(buyer.getId());
                    break;

                case 6:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // =========================================
    // ADD PRODUCT
    // =========================================

    public static void addProduct() {

        try {

            System.out.print("Enter Product ID: ");
            String id = scanner.nextLine();

            System.out.print("Enter Product Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Price: ");
            double price = readDouble();

            System.out.print("Enter Quantity: ");
            int quantity = readInt();

            if (id.isEmpty() || name.isEmpty()) {

                throw new InvalidProductException("Product ID and name cannot be empty.");
            }

            if (price <= 0) {

                throw new InvalidProductException("Price must be greater than zero.");
            }

            if (quantity < 0) {

                throw new InvalidProductException("Quantity cannot be negative.");
            }

            if (productManager.searchProduct(id) != null) {

                throw new InvalidProductException("Product ID already exists.");
            }

            Product product = new Product(
                            id,
                            name,
                            price,
                            quantity
                    );

            productManager.addProduct(product);

        } catch (InvalidProductException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }

    // =========================================
    // UPDATE PRODUCT
    // =========================================

    public static void updateProduct() {

        System.out.print("Enter Product ID: ");

        String id = scanner.nextLine();

        Product product = productManager.searchProduct(id);

        if (product == null) {

            System.out.println("Product not found.");

            return;
        }

        System.out.print("Enter New Product Name: ");

        String name = scanner.nextLine();

        System.out.print("Enter New Price: ");

        double price = readDouble();

        System.out.print("Enter New Quantity: ");

        int quantity = readInt();

        if (price <= 0 || quantity < 0) {

            System.out.println("Invalid price or quantity.");

            return;
        }

        productManager.updateProduct(
                id,
                name,
                price,
                quantity
        );
    }

    // =========================================
    // DELETE PRODUCT
    // =========================================

    public static void deleteProduct() {

        System.out.print("Enter Product ID: ");

        String id = scanner.nextLine();

        productManager.deleteProduct(id);
    }

    // =========================================
    // SEARCH PRODUCT
    // =========================================

    public static void searchProduct() {

        System.out.print("Enter Product ID: ");

        String id = scanner.nextLine();

        Product product = productManager.searchProduct(id);

        if (product != null) {

            System.out.println("\nProduct Found:");

            System.out.println(product);

        } else {

            System.out.println("Product not found.");
        }
    }

    // =========================================
    // PLACE ORDER
    // =========================================

    public static void placeOrder(String buyerId) {

        try {

            System.out.print("Enter Product ID: ");

            String productId = scanner.nextLine();

            System.out.print("Enter Quantity: ");

            int quantity = readInt();

            orderManager.placeOrder(
                    buyerId,
                    productId,
                    quantity,
                    productManager
            );

        } catch (InvalidOrderException e) {

            System.out.println("Invalid Order: " + e.getMessage());

        } catch (OutOfStockException e) {

            System.out.println("Stock Error: " + e.getMessage());
        }
    }

    // =========================================
    // UPDATE ORDER
    // =========================================

    public static void updateOrder() {

        System.out.print("Enter Order ID: ");

        String orderId = scanner.nextLine();

        System.out.println("\nSelect New Status:");

        System.out.println("1. CONFIRMED");

        System.out.println("2. SHIPPED");

        System.out.println("3. DELIVERED");

        System.out.println("4. CANCELLED");

        System.out.print("Enter choice: ");

        int choice = readInt();

        String status;

        switch (choice) {

            case 1:
                status = "CONFIRMED";
                break;

            case 2:
                status = "SHIPPED";
                break;

            case 3:
                status = "DELIVERED";
                break;

            case 4:
                status = "CANCELLED";
                break;

            default:
                System.out.println("Invalid status.");

                return;
        }

        orderManager.updateOrderStatus(
                orderId,
                status
        );
    }

    // =========================================
    // INTEGER INPUT
    // =========================================

    public static int readInt() {

        while (true) {

            try {

                String input = scanner.nextLine();

                return Integer.parseInt(input);

            } catch (NumberFormatException e) {

                System.out.print("Enter a valid number: ");
            }
        }
    }

    // =========================================
    // DOUBLE INPUT
    // =========================================

    public static double readDouble() {

        while (true) {

            try {

                String input = scanner.nextLine();

                return Double.parseDouble(input);

            } catch (NumberFormatException e) {

                System.out.print("Enter a valid decimal number: ");
            }
        }
    }
}
