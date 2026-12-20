package farmconnect;

public interface FarmConnectOperations {
    void addProduct(Product product);

    void updateProduct(String productId,
                       String productName,
                       double price,
                       int quantity);

    void deleteProduct(String productId);

    void viewProducts();

    Product searchProduct(String productId);

    void sortProductsByPrice();
}
