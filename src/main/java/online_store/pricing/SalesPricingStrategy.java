package online_store.pricing;

import online_store.model.Item;

public interface SalesPricingStrategy {
    double computePrice(Item item, int quantity);
}
