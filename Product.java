package farmconnect;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private int quantity;

    public Product(String productId, String productName,
                   double price, int quantity) {

        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void increaseQuantity(int quantity) {
        this.quantity = this.quantity + quantity;
    }

    public void decreaseQuantity(int quantity) {
        this.quantity = this.quantity - quantity;
    }

    @Override
    public String toString() {

        return "Product ID: " + productId
                + " | Product: " + productName
                + " | Price: Rs." + price
                + " | Quantity: " + quantity;
    }
}
