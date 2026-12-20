package farmconnect;

public class ProductManager implements FarmConnectOperations{
    private Product[] products = new Product[50];
    private int productCount = 0;

    @Override
    public void addProduct(Product product) {

        if (productCount >= products.length) {
            System.out.println("Product storage is full.");
            return;
        }

        products[productCount] = product;
        productCount++;

        System.out.println("Product added successfully.");
    }

    @Override
    public void updateProduct(String productId,
                              String productName,
                              double price,
                              int quantity) {

        Product product = searchProduct(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        product.setProductName(productName);
        product.setPrice(price);
        product.setQuantity(quantity);

        System.out.println("Product updated successfully.");
    }

    @Override
    public void deleteProduct(String productId) {

        int index = -1;

        for (int i = 0; i < productCount; i++) {

            if (products[i].getProductId()
                    .equalsIgnoreCase(productId)) {

                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Product not found.");
            return;
        }

        for (int i = index; i < productCount - 1; i++) {
            products[i] = products[i + 1];
        }

        products[productCount - 1] = null;
        productCount--;

        System.out.println("Product deleted successfully.");
    }

    @Override
    public void viewProducts() {

        if (productCount == 0) {
            System.out.println("No products available.");
            return;
        }

        System.out.println("\n========== PRODUCT LIST ==========");

        for (int i = 0; i < productCount; i++) {
            System.out.println(products[i]);
        }
    }

    @Override
    public Product searchProduct(String productId) {

        for (int i = 0; i < productCount; i++) {

            if (products[i].getProductId()
                    .equalsIgnoreCase(productId)) {

                return products[i];
            }
        }

        return null;
    }

    public Product searchProductByName(String productName) {

        for (int i = 0; i < productCount; i++) {

            if (products[i].getProductName()
                    .equalsIgnoreCase(productName)) {

                return products[i];
            }
        }

        return null;
    }

    @Override
    public void sortProductsByPrice() {

        for (int i = 0; i < productCount - 1; i++) {

            for (int j = 0; j < productCount - i - 1; j++) {

                if (products[j].getPrice()
                        > products[j + 1].getPrice()) {

                    Product temp = products[j];

                    products[j] = products[j + 1];

                    products[j + 1] = temp;
                }
            }
        }

        System.out.println("Products sorted by price.");
    }

    public Product[] getProducts() {
        return products;
    }

    public int getProductCount() {
        return productCount;
    }
}
