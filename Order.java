package farmconnect;

public class Order {
    private String orderId;
    private String buyerId;
    private String productId;
    private String productName;
    private int quantity;
    private double totalAmount;
    private String status;

    public Order(String orderId,
                 String buyerId,
                 String productId,
                 String productName,
                 int quantity,
                 double totalAmount,
                 String status) {

        this.orderId = orderId;
        this.buyerId = buyerId;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {

        return "Order ID: " + orderId
                + " | Buyer ID: " + buyerId
                + " | Product: " + productName
                + " | Quantity: " + quantity
                + " | Total: Rs." + totalAmount
                + " | Status: " + status;
    }
}
