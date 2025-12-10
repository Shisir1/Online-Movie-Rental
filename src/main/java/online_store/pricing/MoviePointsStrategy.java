package online_store.pricing;

import online_store.model.Item;

public class MoviePointsStrategy implements RewardsPointsStrategy {
    @Override
    public int computePoints(Item item, int days, int quantity, boolean isPurchased) {
        if (isPurchased) return quantity * 2;

        // 7 points bonus for renting more than 7 days
        return (days > 7) ? quantity * 2 + 7 : 2;
    }

}
