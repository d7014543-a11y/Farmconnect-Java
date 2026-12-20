package farmconnect;

public class OrderManager {
    private Order[] orders = new Order[100];
    private int orderCount = 0;
    private int orderNumber = 1;

    public void placeOrder(String buyerId,
                           String productId,
                           int quantity,
                           ProductManager productManager)
            throws InvalidOrderException, OutOfStockException {

        if (buyerId == null || buyerId.isEmpty()) {
            throw new InvalidOrderException(
                    "Buyer ID cannot be empty.");
        }

        if (productId == null || productId.isEmpty()) {
            throw new InvalidOrderException(
                    "Product ID cannot be empty.");
        }

        if (quantity <= 0) {
            throw new InvalidOrderException(
                    "Quantity must be greater than zero.");
        }

        Product product =
                productManager.searchProduct(productId);

        if (product == null) {
            throw new InvalidOrderException(
                    "Product not found.");
        }

        if (product.getQuantity() == 0) {
            throw new OutOfStockException(
                    "Product is out of stock.");
        }

        if (quantity > product.getQuantity()) {
            throw new OutOfStockException(
                    "Only " + product.getQuantity()
                            + " units are available.");
        }

        double totalAmount =
                product.getPrice() * quantity;

        product.decreaseQuantity(quantity);

        String orderId = "O" + orderNumber;
        orderNumber++;

        Order order = new Order(
                orderId,
                buyerId,
                productId,
                product.getProductName(),
                quantity,
                totalAmount,
                "PLACED"
        );

        orders[orderCount] = order;
        orderCount++;

        System.out.println("\nOrder placed successfully!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Product: "
                + product.getProductName());
        System.out.println("Quantity: " + quantity);
        System.out.println("Total Amount: Rs."
                + totalAmount);
    }

    public void viewAllOrders() {

        if (orderCount == 0) {
            System.out.println("No orders available.");
            return;
        }

        System.out.println("\n========== ALL ORDERS ==========");

        for (int i = 0; i < orderCount; i++) {
            System.out.println(orders[i]);
        }
    }

    public void viewBuyerOrders(String buyerId) {

        boolean found = false;

        System.out.println("\n========== ORDER HISTORY ==========");

        for (int i = 0; i < orderCount; i++) {

            if (orders[i].getBuyerId()
                    .equalsIgnoreCase(buyerId)) {

                System.out.println(orders[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println(
                    "No orders found for this buyer.");
        }
    }

    public void updateOrderStatus(String orderId,
                                  String newStatus) {

        for (int i = 0; i < orderCount; i++) {

            if (orders[i].getOrderId()
                    .equalsIgnoreCase(orderId)) {

                orders[i].setStatus(newStatus);

                System.out.println(
                        "Order status updated successfully.");

                return;
            }
        }

        System.out.println("Order not found.");
    }
}
