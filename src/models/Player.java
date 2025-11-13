package models;

import exceptions.NegativeAmountException;
import exceptions.NotEnoughCreditsException;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String username; // Brugeres brugernavn
    private int credits; // Brugeres antal credits
    private List<String> inventory; // Inventory til items

    public Player(String username, int credits) {
        this.username = username;
        this.credits = credits;
        this.inventory = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public int getCredits() {
        return credits;
    }

    public List<String> getInventory() {
        return inventory;
    }

    public void addCredits(int amount) {
        if (amount < 0) {
            throw new NegativeAmountException("Du kan ikke tilføje et negativt antal credits!");
        }
        credits += amount;
    }

    public void useCredits(int amount) throws NotEnoughCreditsException {
        if (credits < amount) {
            throw new NotEnoughCreditsException(username + " har ikke nok credits!");
        }
        credits -= amount;
    }

    public void addItem(String item) {
        inventory.add(item);
    }

    public void showInventory() {
        if (inventory.isEmpty()) {
            System.out.println(username + " har ingen items endnu.");
        } else {
            System.out.println(username + "s inventory:");
            for (String item : inventory) {
                System.out.println("- " + item);
            }
        }
    }

    @Override
    public String toString() {
        return username + " (" + credits + " credits)";
    }
}
