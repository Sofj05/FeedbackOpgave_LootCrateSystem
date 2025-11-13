import models.*;
import exceptions.*;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class LootCrateSystem {

    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Player> players = new ArrayList<>();
    private static ArrayList<LootCrate> crates = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("\n=== Velkommen til LootCrate Systemet ===");

        // Eksempel data
        players.add(new Player("Sofie", 100));
        players.add(new Player("Lukas", 50));

        crates.add(new LootCrate("Basic Crate", 20));
        crates.add(new LootCrate("Epix Crate", 80));

        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createPlayer();
                    break;

                case "2":
                    addCreditsToPlayer();
                    break;

                case "3":
                    openCrate();
                    break;

                case "4":
                    showPlayers();
                    break;

                case "5":
                    showCrates();
                    break;

                case "6":
                    showInventory();
                    break;

                case "7":
                    savePlayersToFile();
                    break;

                case "8":
                    System.out.println("Programmet afsluttes...");
                    return;

                default:
                    System.out.println("Ugyldigt valg. Prøv igen.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- LootCrate Menu ---");
        System.out.println("1. Opret spiller");
        System.out.println("2. Tilføj credits til spiller");
        System.out.println("3. Åbn crate");
        System.out.println("4. Vis spillere");
        System.out.println("5. Vis crates");
        System.out.println("6. Vis spillerens inventory");
        System.out.println("7. Gem spillerdata til fil");
        System.out.println("8. Afslut");
        System.out.print("Vælg: ");
    }

    // --- Opret spiller ---
    private static void createPlayer() {
        System.out.print("Indtast brugernavn: ");
        String name = scanner.nextLine().trim();

        System.out.print("Start credits: ");
        int credits = Integer.parseInt(scanner.nextLine());

        players.add(new Player(name, credits));
        System.out.println("Spiller '" + name + "' blev oprettet med " + credits + " credits.");
    }

    // --- Tilføj credits ---
    private static void addCreditsToPlayer() {
        try {
            Player player = choosePlayer();
            if (player == null) return;

            System.out.print("Hvor mange credits vil du tilføje? ");
            int amount = Integer.parseInt(scanner.nextLine());
            player.addCredits(amount);

            System.out.println("✅ " + player.getUsername() + " har nu " + player.getCredits() + " credits.");

        } catch (NegativeAmountException e) {
            System.out.println("❌ Fejl: " + e.getMessage());
        } catch (PlayerNotFoundException e) {
            System.out.println("❌ Fejl: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Uventet fejl: " + e.getMessage());
        }
    }

    // --- Åbn crate ---
    private static void openCrate() {
        try {
            Player player = choosePlayer();
            if (player == null) return;
            LootCrate crate = chooseCrate();
            if (crate == null) return;

            crate.open(player);
            System.out.println("🎉 " + player.getUsername() + " har nu " + player.getCredits() + " credits tilbage.");

        } catch (NotEnoughCreditsException e) {
            System.out.println("❌ Fejl: " + e.getMessage());
        } catch (PlayerNotFoundException e) {
            System.out.println("❌ Fejl: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Uventet fejl: " + e.getMessage());
        }
    }

    // --- Vis spillere ---
    private static void showPlayers() {
        if (players.isEmpty()) {
            System.out.println("Ingen spillere oprettet endnu.");
            return;
        }
        System.out.println("\n--- Spillere ---");
        for (Player p : players) {
            System.out.println(p);
        }
    }

    // --- Vis crates ---
    private static void showCrates() {
        System.out.println("\n--- Crates ---");
        for (LootCrate c : crates) {
            System.out.println(c);
        }
    }

    // --- Vis inventory ---
    private static void showInventory() {
        try {
            Player player = choosePlayer();
            player.showInventory();
        } catch (PlayerNotFoundException e) {
            System.out.println("❌ Fejl: " + e.getMessage());
        }
    }

    // --- Gem spillerdata til fil ---
    private static void savePlayersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("players.txt"))) {
            for (Player p : players) {
                writer.write(p.getUsername() + ";" + p.getCredits() + ";" + p.getInventory());
                writer.newLine();
            }
            System.out.println("💾 Spillerdata gemt i players.txt");
        } catch (IOException e) {
            System.out.println("❌ Fejl ved skrivning til fil: " + e.getMessage());
        }
    }

    // --- Hjælpefunktioner ---
    private static Player choosePlayer() throws PlayerNotFoundException {
        if (players.isEmpty()) {
            throw new PlayerNotFoundException("Der findes ingen spillere i systemet.");
        }
        System.out.println("\nTilgængelige spillere:");
        for (Player p : players) {
            System.out.println("- " + p.getUsername());
        }
        System.out.print("Skriv spillernavn: ");
        String name = scanner.nextLine().trim();

        return players.stream()
                .filter(p -> p.getUsername().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new PlayerNotFoundException("Spiller '" + name + "' blev ikke fundet."));
    }

    private static LootCrate chooseCrate() {
        System.out.println("\nTilgængelige crates:");
        for (LootCrate c : crates) {
            System.out.println("- " + c.getId() + " (" + c.getPrice() + " credits)");
        }
        System.out.print("Skriv crate-navn: ");
        String name = scanner.nextLine().trim();

        return crates.stream()
                .filter(c -> c.getId().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }
}