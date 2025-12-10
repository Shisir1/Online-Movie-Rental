package online_store.reward;

import online_store.store.Transaction;
import online_store.model.ItemCategory;

import java.util.Optional;

public interface RewardStrategy {
    Optional<ItemCategory> applyReward(Transaction tx, ItemCategory category);
}
