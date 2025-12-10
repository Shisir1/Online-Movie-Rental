package online_store.pricing.impl;

import online_store.model.Item;
import online_store.pricing.RentalPricingStrategy;

public class MovieRentalPricing implements RentalPricingStrategy {
    @Override
    public double computePrice(Item item, int days) {
        //let's give some discount if they are renting more than specific days on top of coupons
        double rate = item.basePrice();
        if (days > 7) return rate * days * 0.85;
        if (days > 3) return rate * days * 0.95;

        return rate * days;
    }
}
