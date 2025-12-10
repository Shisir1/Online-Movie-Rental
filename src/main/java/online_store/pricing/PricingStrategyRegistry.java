package store.pricing;

import store.model.ItemCategory;
import store.model.RentalPricingStrategy;
import store.model.RewardsPointsStrategy;
import store.model.SalesPricingStrategy;

import java.util.EnumMap;
import java.util.Map;

import static java.lang.Integer.parseInt;

public class PricingStrategyRegistry {
    private final Map<ItemCategory, RentalPricingStrategy> rentalMap = new EnumMap<>(ItemCategory.class);
    private final Map<ItemCategory, SalesPricingStrategy> salesMap = new EnumMap<>(ItemCategory.class);
    private final Map<ItemCategory, RewardsPointsStrategy>  rewardsPointsMap = new EnumMap<>(ItemCategory.class);

    public void register(ItemCategory category,
                         RentalPricingStrategy rental,
                         SalesPricingStrategy sales,
                         RewardsPointsStrategy rewards) {
        if (rental != null) rentalMap.put(category, rental);
        if (sales != null) salesMap.put(category, sales);
        if (rewards != null) rewardsPointsMap.put(category, rewards);
    }

    public RentalPricingStrategy getRentalStrategy(ItemCategory category) {
        return rentalMap.getOrDefault(category, (item, days) -> item.basePrice() * days);
    }

    public SalesPricingStrategy getSalesStrategy(ItemCategory category) {
        return salesMap.getOrDefault(category, (item, quantity) -> item.basePrice() * quantity);
    }

    public RewardsPointsStrategy getRewardsStrategy(ItemCategory category) {
        return rewardsPointsMap.getOrDefault(category, (item, days, quantity,  purchased) -> purchased ? quantity * 2 : 2);
    }
}
