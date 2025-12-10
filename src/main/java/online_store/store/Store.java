package online_store.store;

import online_store.coupon.Coupon;
import online_store.model.*;
import online_store.pricing.PricingStrategyRegistry;
import online_store.pricing.RentalPricingStrategy;
import online_store.pricing.SalesPricingStrategy;
import online_store.reward.RewardStrategy;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class Store {
    private final Map<Long, Item> inventory = new HashMap<>();
    private final PricingStrategyRegistry registry;
    private final List<Transaction> transactions = new ArrayList<>();
    private final AtomicLong txIdGen =  new AtomicLong(1);
    private final Map<Long, Customer> customers = new HashMap<>();
    private final List<RewardStrategy> rewardStrategies = new ArrayList<>();

    public Store(PricingStrategyRegistry registry) {
        this.registry = registry;
    }

    public void registerRewardStrategy(RewardStrategy rewardStrategy) {
        rewardStrategies.add(rewardStrategy);
    }

    public void addItem(Item item) {
        inventory.put(item.id(), item);
    }
    public Optional<Item> findItem(long id){
        return Optional.ofNullable(inventory.get(id));
    }

    public void addCustomer(Customer customer){
        customers.put(customer.getCustomerId(), customer);
    }
    public Optional<Customer> findCustomer(long id){
        return Optional.ofNullable(customers.get(id));
    }

    public RentalTransaction rent(long customerId, long itemId, int days, int quantity, Coupon coupon){
        Customer customer = customers.get(customerId);
        if (customer == null){throw new IllegalArgumentException("Customer not found!" + customerId);}

        Item item = inventory.get(itemId);
        if (item == null) throw new NoSuchElementException("Item not found!!!");

        RentalPricingStrategy rps = registry.getRentalStrategy(item.category());
        double price = rps.computePrice(item, days);



        if (coupon != null) price = coupon.apply(price);

        int points = registry.getRewardsStrategy(item.category()).computePoints(item, days, quantity, false);

        long txId = txIdGen.getAndIncrement();

        RentalTransaction tx = new RentalTransaction(txId, item, new Date(),price, points, days);

        //Free popcorn reward
        applyRewards(tx, item.category());

        synchronized (this) {transactions.add(tx);}
        customer.addTransaction(tx);

        return tx;
    }

    public PurchaseTransaction purchase(long customerId, long itemId, Integer quantity, Coupon coupon){
        Customer customer = customers.get(customerId);
        if (customer == null){throw new IllegalArgumentException("Customer not found!" + customerId);}

        Item item = inventory.get(itemId);
        if (item == null) throw new NoSuchElementException("Item not found!!!");

        SalesPricingStrategy sps = registry.getSalesStrategy(item.category());
        double price = sps.computePrice(item, quantity);

        if (coupon != null) price = coupon.apply(price);
        int points = registry.getRewardsStrategy(item.category()).computePoints(item,0, quantity, true);
        long txId = txIdGen.getAndIncrement();

        PurchaseTransaction tx = new PurchaseTransaction(txId, item, new Date(), price, points, quantity);

        //free popcorn reward
        applyRewards(tx, item.category());

        synchronized (this) {transactions.add(tx);}
        customer.addTransaction(tx);

        return tx;
    }

    private void applyRewards(Transaction transaction, ItemCategory category) {
        for (RewardStrategy strategy : rewardStrategies){
            strategy.applyReward(transaction, category).ifPresent(rewardItem -> {
                System.out.println("FREE REWARD: " + rewardItem);
                transaction.addReward(rewardItem);
            });
        }
    }


    public List<Customer> getAllCustomers() {return new ArrayList<>(customers.values());}
}
