package online_store.coupon;

public class DefaultCoupon implements Coupon {
    private final double percentage;

    public DefaultCoupon(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double apply(double price) {
        return price * (1.0 - percentage);
    }
}
