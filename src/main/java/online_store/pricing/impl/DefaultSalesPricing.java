package online_store.pricing.impl;

import online_store.model.Item;
import online_store.pricing.SalesPricingStrategy;

public class DefaultSalesPricing implements SalesPricingStrategy {
    @Override
    public double computePrice(Item item, int quantity) {
        double price = item.basePrice() * quantity;

        //if buying 3 or more items then 7% discount
        if (quantity >= 3) price *= 0.93;

        return price;
    }
}
