package online_store.store;

import online_store.model.Item;

import java.util.Date;

public class PurchaseTransaction extends Transaction {

    private final int quantity;

    public PurchaseTransaction(long id, Item item, Date date, double amount, int pointsAwarded, int quantity) {
        super(id, item, date, amount, pointsAwarded);
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }
}
