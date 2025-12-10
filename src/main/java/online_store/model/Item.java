package online_store.model;

public interface Item
{
    long id();
    String title();
    ItemCategory category();
    double basePrice();
}
