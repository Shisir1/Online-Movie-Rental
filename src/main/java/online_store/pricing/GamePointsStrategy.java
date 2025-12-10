package store.pricing;

import store.model.Item;
import store.model.RewardsPointsStrategy;

public class GamePointsStrategy implements RewardsPointsStrategy {
    @Override
    public int computePoints(Item item, int days, int quantity, boolean isPurchased) {
        if (isPurchased) {return quantity * 2;}

        //if renting for more than 7 days 7 points extra
        return (days > 7) ? quantity * 2 + 7 : 2;
    }
}
