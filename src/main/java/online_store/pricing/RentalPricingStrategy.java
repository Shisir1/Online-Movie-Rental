package store.model;

public interface RentalPricingStrategy {
    double computePrice(Item item, int days);
}
