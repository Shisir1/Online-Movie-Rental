package store.model;

import java.util.Optional;

public interface RewardsPointsStrategy {
    int computePoints(Item item, int days, int quantity, boolean isPurchased);
}
