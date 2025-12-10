package store.pricing;

import store.coupon.PurchaseTransaction;
import store.coupon.RentalTransaction;
import store.coupon.Transaction;
import store.model.ItemCategory;
import store.model.RewardStrategy;

import java.util.Optional;

public class FreePopcornRewardStrategy implements RewardStrategy {
    private final int thresholdDaysOrQuantityOrNoItem;

    public FreePopcornRewardStrategy(int threshold) {
        this.thresholdDaysOrQuantityOrNoItem = threshold;
    }

    @Override
    public Optional<ItemCategory> applyReward(Transaction tx) {
        boolean qualifies = false;

        //if renting for more than 15 days
        if (tx instanceof RentalTransaction rental) {
            qualifies = rental.getDays() > 15;
        }

        //if purchase amount is greater than $100 or purchased more than 10 items
        if (tx instanceof PurchaseTransaction purchase) {
            qualifies = (purchase.getAmount() > 100 || purchase.getQuantity() > 10);
        }

        return qualifies ? Optional.of(ItemCategory.POPCORN) :  Optional.empty();
    }
}
