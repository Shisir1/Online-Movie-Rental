package store.model;

import store.coupon.Transaction;

import java.util.Optional;

public interface RewardStrategy {
    Optional<ItemCategory> applyReward(Transaction tx);
}
