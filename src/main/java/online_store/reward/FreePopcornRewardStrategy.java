package online_store.reward;

import online_store.store.PurchaseTransaction;
import online_store.store.RentalTransaction;
import online_store.store.Transaction;
import online_store.model.ItemCategory;

import java.util.Optional;

public class FreePopcornRewardStrategy implements RewardStrategy {
    private final int thresholdDaysOrQuantityOrNoItem;

    public FreePopcornRewardStrategy(int threshold) {
        this.thresholdDaysOrQuantityOrNoItem = threshold;
    }

    @Override
    public Optional<ItemCategory> applyReward(Transaction tx, ItemCategory category) {
        boolean qualifies = false;

        //if renting for more than 15 days
        if (tx instanceof RentalTransaction rental && category.equals(ItemCategory.MOVIE)) {
            qualifies = rental.getDays() > 15;
        }

        //if purchase amount is greater than $100 or purchased more than 10 items
        if (tx instanceof PurchaseTransaction purchase && category.equals(ItemCategory.MOVIE)) {
            qualifies = (purchase.getAmount() > 50 || purchase.getQuantity() > 10);
        }

        return qualifies ? Optional.of(ItemCategory.POPCORN) :  Optional.empty();
    }
}
