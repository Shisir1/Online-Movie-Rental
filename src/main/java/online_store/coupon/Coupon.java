package online_store.coupon;

public interface Coupon {
    //to return new price after discount
    double apply(double price);
}
