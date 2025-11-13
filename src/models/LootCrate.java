package models;

import exceptions.NotEnoughCreditsException;

import java.util.Random;

public class LootCrate {
    private String id;
    private int price;
    private static final String[] ITEMS = {
            "Guldsværd", "Trylledrik", "Sjælden rustning", "Legendary Hat", "Potion", "XP Boost"
    };

    public LootCrate(String id, int price) {
        this.id = id;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public void open(Player player) throws NotEnoughCreditsException {
        player.useCredits(price);
        String reward = randomItem();
        player.addItem(reward);
        System.out.println("🎁 " + player.getUsername() + " har åbnet crate '" + id + "' og fået: " + reward + "!");
    }

    private String randomItem() {
        Random rand = new Random();
        return ITEMS[rand.nextInt(ITEMS.length)];
    }

    @Override
    public String toString() {
        return id + " (Pris: " + price + " credits)";
    }
}