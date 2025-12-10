package store.pricing;

import store.model.Item;
import store.model.SalesPricingStrategy;

import java.util.Optional;

public class DefaultSalesPricing implements SalesPricingStrategy {
    @Override
    public double computePrice(Item item, int quantity) {
        double price = item.basePrice() * quantity;

        //if buying 3 or more items then 7% discount
        if (quantity >= 3) price *= 0.93;

        return price;
    }
}
