package store.model;

public interface Coupon {
    //to return new price after discount
    double apply(double price);
}
