package strategy.pay;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

    private List<Item> items;

    public ShoppingCart() {
        items = new ArrayList<Item>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public void pay(PaymentStrategy paymentStrategy) {
        int amount = 0;
        for (Item item : items) {
            amount += item.price;
        }
        paymentStrategy.pay(amount);
    }
}
