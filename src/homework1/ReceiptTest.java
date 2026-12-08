package homework1;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReceiptTest {

    @Test
    void calculateTotalPrice() {
        Product product = new Product("Подписка на чатгпт", 2300);
        // 3 подписки в одном чеке
        Receipt receipt = new Receipt(product, 3);
        assertEquals(6900, receipt.getTotalPrice());
    }

    @Test
    void receiptDontChangeAfterProductChange() {
        Product product = new Product("Подписка на чатгпт", 2300);
        Receipt receipt = new Receipt(product, 1);

        // продукт изменяется
        product.setPrice(2500);
        product.setName("Новая подписка");
        // цена изменилась
        assertEquals(2500, product.getPrice());

        // в объекте цена и название прежние
        assertEquals(2300, receipt.getTotalPrice());
        assertEquals("Подписка на чатгпт", receipt.getProduct().getName());
    }

    @Test
    void receiptDontChangeAfterProductGetterChanges() {
        Product product = new Product("Подписка на чатгпт", 2300);
        Receipt receipt = new Receipt(product, 1);

        // через геттер изменить тоже не получится
        receipt.getProduct().setPrice(500);
        receipt.getProduct().setName("Подписка на клод");

        // неизменные цена и название
        assertEquals(2300, receipt.getTotalPrice());
        assertEquals("Подписка на чатгпт", receipt.getProduct().getName());
    }

    @Test
    void needToCreateNewReceiptToChangePrice() {
        Product product = new Product("Подписка на чатгпт", 2300);
        Receipt firstReceipt = new Receipt(product, 1);

        product.setPrice(3000);

        Receipt secondReceipt = new Receipt(product, 1);

        // в старом чеке старая цена
        assertEquals(2300, firstReceipt.getTotalPrice());
        // уже в новом чеке другая цена
        assertEquals(3000, secondReceipt.getTotalPrice());
    }
}