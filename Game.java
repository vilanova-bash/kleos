import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class Game {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ArrayList<Warrior> heroes = new ArrayList<>();

        heroes.add(new Warrior("Achilles", "Achaean", 30, 10));
        heroes.add(new Warrior("Ajax", "Achaean", 22, 16));
        heroes.add(new Warrior("Odysseus", "Achaean", 24, 12));
        heroes.add(new Warrior("Hector", "Trojan", 26, 14));
        heroes.add(new Warrior("Paris", "Trojan", 20, 8));
        heroes.add(new Warrior("Aeneas", "Trojan", 23, 13));

        System.out.println("=== KLEOS: DUELS BEFORE TROY ===");
        System.out.println("Choose your hero:");

        for (int i = 0; i < heroes.size(); i++) {
            Warrior hero = heroes.get(i);
            System.out.println((i + 1) + " - " + hero.getName()
                    + " (" + hero.getArmy() + ") | strength " + hero.getStrength()
                    + " | defense " + hero.getDefense());
        }

        int choice = readNumber(1, heroes.size());
        Warrior player = heroes.get(choice - 1);

        ArrayList<Warrior> enemies = new ArrayList<>();

        for (Warrior hero : heroes) {
            if (!hero.getArmy().equals(player.getArmy())) {
                enemies.add(hero);
            }
        }

        Collections.shuffle(enemies);

        System.out.println("\nYou fight for the " + player.getArmy() + " army as " + player.getName() + ".");

        int round = 1;

        for (Warrior enemy : enemies) {
            System.out.println("\n--- Duel " + round + " of " + enemies.size() + ": "
                    + player.getName() + " vs " + enemy.getName() + " ---");

            boolean won = duel(player, enemy);

            if (!won) {
                System.out.println("\n" + player.getName() + " has fallen. The campaign is over.");
                break;
            }

            player.addHonor(50);
            System.out.println(player.getName() + " wins and earns 50 kleos.");
            player.restoreHealth();
            round++;
        }

        System.out.println("\nTotal kleos: " + player.getHonor());

        if (player.getHonor() == 150) {
            System.out.println("Your name will be sung for ages.");
        } else if (player.getHonor() > 0) {
            System.out.println("You fought bravely, but glory is not yet yours.");
        } else {
            System.out.println("The gods were not on your side today.");
        }
    }

    static boolean duel(Warrior player, Warrior enemy) {
        while (player.isAlive() && enemy.isAlive()) {
            System.out.println("\n" + player.getName() + ": " + player.getHealth() + " HP | "
                    + enemy.getName() + ": " + enemy.getHealth() + " HP");
            System.out.println("1 - attack");
            System.out.println("2 - defend");

            int action = readNumber(1, 2);
            boolean enemyAttacks = Math.random() < 0.7;

            if (action == 2) {
                player.defend();
            }

            if (!enemyAttacks) {
                enemy.defend();
            }

            if (action == 1) {
                player.attack(enemy);
            }

            if (enemy.isAlive() && enemyAttacks) {
                enemy.attack(player);
            }

            player.stopDefending();
            enemy.stopDefending();
        }

        return player.isAlive();
    }

    static int readNumber(int min, int max) {
        while (true) {
            System.out.print("> ");

            if (scanner.hasNextInt()) {
                int number = scanner.nextInt();

                if (number >= min && number <= max) {
                    return number;
                }
            } else if (scanner.hasNext()) {
                scanner.next();
            } else {
                System.exit(0);
            }

            System.out.println("Choose a number from " + min + " to " + max + ".");
        }
    }
}
