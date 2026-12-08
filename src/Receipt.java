public final class Order {

    private final Product product;
    private final int quantity;

    public Order(Product product, int quantity) {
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