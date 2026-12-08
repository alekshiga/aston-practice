package homework1;

public final class Receipt {

    private final Product product;
    private final int quantity;

    public Receipt(Product product, int quantity) {
        this.product = new Product(
                product.getName(),
                product.getPrice()
        );

        this.quantity = quantity;
    }

    public Product getProduct() {
        return new Product(
                product.getName(),
                product.getPrice()
        );
    }

    public int getQuantity() {
        return quantity;
    }

    public int getTotalPrice() {
        return product.getPrice() * quantity;
    }
}