package store;

import rental.pricing.BookRentalPricing;
import store.coupon.*;
import store.model.BasicItem;
import store.model.Customer;
import store.model.ItemCategory;
import store.model.StatementFormatter;
import store.pricing.*;

public class Main {
    public static void main(String[] args) {

        StatementFormatter formatter = new StatementFormatter();
        formatter.generateTextStatement();
    }

}