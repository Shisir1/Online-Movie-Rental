package online_store.store;

import online_store.model.Item;
import online_store.model.ItemCategory;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Transaction {
    protected final long id;
    protected final Item item;
    protected final Date date;
    protected final double amount;
    protected final int pointsAwarded;
    protected final List<ItemCategory> rewards = new ArrayList<>();

    public Transaction(long id, Item item, Date date, double amount, int pointsAwarded) {
        this.id = id;
        this.item = item;
        this.date = date;
        this.amount = amount;
        this.pointsAwarded = pointsAwarded;
    }

    public long getId() {return id;}
    public Item getItem() {return item;}
    public Date getDate() {return date;}
    public double getAmount() {return amount;}
    public int getPointsAwarded() {return pointsAwarded;}

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", item=" + item +
                ", date=" + date +
                ", amount=" + amount +
                ", pointsAwarded=" + pointsAwarded +
                ", rewards=" + rewards +
                '}';
    }

    public void addReward(ItemCategory rewardItem) {
        rewards.add(rewardItem);
    }
    public List<ItemCategory> getRewards() {return rewards;}
}
