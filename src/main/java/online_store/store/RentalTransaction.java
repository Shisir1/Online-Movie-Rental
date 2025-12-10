package online_store.store;

import online_store.model.Item;

import java.util.Date;

public class RentalTransaction extends Transaction {
    private final int days;

    public RentalTransaction(long id, Item item, Date date, double amount, int pointsAwarded, int days) {
        super(id, item, date, amount, pointsAwarded);
        this.days = days;
    }

    public int getDays() {
        return days;
    }
}
