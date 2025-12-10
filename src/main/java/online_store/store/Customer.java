package store.model;

import store.coupon.Transaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Customer {
    private final long customerId;
    private final String name;
    private final String email;
    private int rewardPoints;
    private final List<Transaction> transactions = new ArrayList<>();

    public Customer(long customerId, String name, String email)
    {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.rewardPoints = 0;
    }

    public long getCustomerId(){return customerId;}
    public String getName(){return name;}
    public String getEmail(){return email;}

    public synchronized void addTransaction(Transaction transaction)
    {
        transactions.add(transaction);
        addPoints(transaction.getPointsAwarded());
    }

    public synchronized List<Transaction> getTransactions(){
        return Collections.unmodifiableList(new ArrayList<>(transactions));
    }

    private synchronized void addPoints(int pointsAwarded) {
        rewardPoints += pointsAwarded;
    }

    public synchronized int getRewardPoints(){return rewardPoints;}

    public double getTotalPrice()
    {
        return transactions.stream().mapToDouble(Transaction::getAmount).sum();
    }

    @Override
    public String toString(){
        return String.format("Customer[%d] %s (points: %d, total: %.2f)", customerId, name, rewardPoints, getTotalPrice());
    }
}
