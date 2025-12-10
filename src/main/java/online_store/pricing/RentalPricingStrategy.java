package online_store.pricing;

import online_store.model.Item;

public interface RentalPricingStrategy {
    double computePrice(Item item, int days);
}
