package online_store.pricing.impl;

import online_store.model.Item;
import online_store.pricing.RentalPricingStrategy;

public class BookRentalPricing implements RentalPricingStrategy {
    @Override
    public double computePrice(Item item, int days) {
        double rate = item.basePrice();

        //if renting more than $20, 10% discount
        if (item.basePrice() > 20) return rate * days * 0.90;
        return rate * days;
    }
}
