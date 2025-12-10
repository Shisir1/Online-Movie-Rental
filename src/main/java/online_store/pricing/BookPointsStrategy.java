package store.pricing;

import store.model.Item;
import store.model.RewardsPointsStrategy;

public class BookPointsStrategy implements RewardsPointsStrategy {
    @Override
    public int computePoints(Item item, int days, int quantity, boolean isPurchased) {
        if (isPurchased) { return quantity;}

        // 7 points extra for renting more than 7 days
        if (days > 7) return quantity * 2 + 7;

        return quantity * 2;
    }
}
