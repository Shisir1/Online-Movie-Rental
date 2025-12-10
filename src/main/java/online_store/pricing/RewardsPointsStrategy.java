package online_store.pricing;

import online_store.model.Item;

public interface RewardsPointsStrategy {
    int computePoints(Item item, int days, int quantity, boolean isPurchased);
}
