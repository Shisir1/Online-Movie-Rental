package online_store.store;

import online_store.model.BasicItem;
import online_store.model.ItemCategory;
import online_store.pricing.impl.BookRentalPricing;
import online_store.coupon.*;
import online_store.pricing.*;
import online_store.pricing.impl.DefaultSalesPricing;
import online_store.pricing.impl.GameRentalPricing;
import online_store.pricing.impl.MovieRentalPricing;
import online_store.reward.FreePopcornRewardStrategy;

public class StatementFormatter {

    public void generateTextStatement(){
        PricingStrategyRegistry reg = new PricingStrategyRegistry();

        //register strategies
        reg.register(ItemCategory.MOVIE, new MovieRentalPricing(), new DefaultSalesPricing(), new MoviePointsStrategy());
        reg.register(ItemCategory.VIDEO_GAMES, new GameRentalPricing(), new DefaultSalesPricing(), new GamePointsStrategy());
        reg.register(ItemCategory.BOOK, new BookRentalPricing(), new DefaultSalesPricing(), new BookPointsStrategy());
        //default for other categories will be fallback implementations

        Store store = new Store(reg);
        //adding items
        store.addItem(new BasicItem(1, "The Matrix", ItemCategory.MOVIE, 2.0));
        store.addItem(new BasicItem(2, "FIFA 2025",  ItemCategory.VIDEO_GAMES, 3.5));
        store.addItem(new BasicItem(3, "Clean Java Code", ItemCategory.BOOK, 15.0));
        store.addItem(new BasicItem(4, "Regular Popcorn", ItemCategory.POPCORN, 10.0));

        store.registerRewardStrategy(new FreePopcornRewardStrategy(15));

        Customer shisir = new Customer(100, "Shisir Humagain", "shisir@gmail.com");
        Customer max = new Customer(101, "Max Tracey", "max@gmail.com");
        store.addCustomer(shisir);
        store.addCustomer(max);

        //let's add some transactions for shisir with 10% off coupon and without coupon
        store.rent(shisir.getCustomerId(), 2, 5, 4,  new DefaultCoupon(0.10));
        store.purchase(shisir.getCustomerId(), 3, 11, null );
        store.purchase(shisir.getCustomerId(), 1, 11,  new DefaultCoupon(0.10));

        //let's purchase a book without coupon and rent with coupon
        store.purchase(max.getCustomerId(),4, 3, null);
        store.rent(max.getCustomerId(), 1, 16, 3, new DefaultCoupon(0.15));

        //let's print customer summary
        System.out.println("\n--- Statements ---");
        for (Customer c: store.getAllCustomers()){
            System.out.println(c);
            System.out.println("Transactions:");
            for (Transaction t : c.getTransactions()){
                System.out.println(" " + t);
            }
            System.out.println();
        }

        System.out.printf("%s, Your total is: $%.2f\n", shisir.getName(),shisir.getTotalPrice());
        System.out.printf("Total Points Earned: " + shisir.getRewardPoints());

        System.out.printf("\n%s, Your total is: $%.2f\n",max.getName(),max.getTotalPrice());
        System.out.println("Total Points Earned: " + max.getRewardPoints());
    }
}
