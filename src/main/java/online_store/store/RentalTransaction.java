package store.coupon;

import store.model.Item;
import store.model.ItemCategory;

import java.util.Date;
import java.util.List;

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
