package online_store.model;

public record BasicItem(long id, String title, ItemCategory category, double basePrice) implements Item
{
}
