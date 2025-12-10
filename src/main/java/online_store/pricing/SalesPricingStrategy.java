package store.model;

import java.util.Optional;

public interface SalesPricingStrategy {
    double computePrice(Item item, int quantity);
}
