package rental.pricing;

import store.model.Item;
import store.model.RentalPricingStrategy;

public class BookRentalPricing implements RentalPricingStrategy {
    @Override
    public double computePrice(Item item, int days) {
        double rate = item.basePrice();

        //if renting more than $20, 10% discount
        if (item.basePrice() > 20) return rate * days * 0.90;
        return rate * days;
    }
}
