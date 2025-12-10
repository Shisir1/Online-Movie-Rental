package online_store.pricing.impl;

import online_store.model.Item;
import online_store.pricing.RentalPricingStrategy;

public class GameRentalPricing implements RentalPricingStrategy {
    @Override
    public double computePrice(Item item, int days) {
        double rate = item.basePrice() * 1.2;    //let's make it little expensive than movie rental

        //if they are renting for more than 5 days then let's give them 10% discount
        if (days > 5) return rate * days * 0.90;

        return rate * days;
    }
}
