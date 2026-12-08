public class Main {

    public static void main(String[] args) {

        Product product = new Product("Подписка ChatGPT", 2000);

        Receipt order = new Receipt(product, 1);

        System.out.printf("Стоимость %s: %d%n",
                order.getProduct().getName(), order.getTotalPrice());

        // изменили цену товара
        product.setPrice(2500);

        System.out.printf("Стоимость %s: %d%n",
                order.getProduct().getName(), order.getTotalPrice());

        // в прошлых заказах стоимость не меняется
        order.getProduct().setPrice(500);

        System.out.printf("Стоимость %s: %d%n",
                order.getProduct().getName(), order.getTotalPrice());

        Receipt order2 = new Receipt(product, 1);

        // создали второй чек с уже измененной ценой товара
        System.out.printf("Стоимость %s: %d%n",
                order2.getProduct().getName(), order2.getTotalPrice());
    }
}