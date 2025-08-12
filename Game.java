import java.util.Scanner;

// Abstract base class (Abstraction)
abstract class Character {
    private String name;
    private int health;
    private int mana;

    public Character(String name, int health, int mana) {
        this.name = name;
        this.health = health;
        this.mana = mana;
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public int getMana() {
        return mana;
    }

    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) this.health = 0;
        System.out.println(name + " takes " + damage + " damage. Health now: " + health);
    }

    public abstract void attack(Character enemy);
    public abstract void displayStats();
}

// Warrior class (Inheritance + Polymorphism)
class Warrior extends Character {
    public Warrior(String name) {
        super(name, 150, 30);
    }

    @Override
    public void attack(Character enemy) {
        System.out.println(getName() + " swings sword at " + enemy.getName());
        enemy.takeDamage(20);
    }

    @Override
    public void displayStats() {
        System.out.println("👊 Warrior: " + getName() + " | HP: " + getHealth() + " | Mana: " + getMana());
    }
}

// Mage class (Inheritance + Polymorphism)
class Mage extends Character {
    public Mage(String name) {
        super(name, 80, 100);
    }

    @Override
    public void attack(Character enemy) {
        if (getMana() >= 20) {
            System.out.println(getName() + " casts Fireball at " + enemy.getName());
            enemy.takeDamage(30);
        } else {
            System.out.println(getName() + " is out of mana and uses staff to hit!");
            enemy.takeDamage(10);
        }
    }

    @Override
    public void displayStats() {
        System.out.println("🔮 Mage: " + getName() + " | HP: " + getHealth() + " | Mana: " + getMana());
    }
}

// Main Game Class
public class Game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== RPG Character Battle ===");

        // Player 1
        System.out.print("Enter name for Player 1: ");
        String name1 = scanner.nextLine();
        System.out.print("Choose class (1 = Warrior, 2 = Mage): ");
        int class1 = scanner.nextInt();
        Character player1 = (class1 == 1) ? new Warrior(name1) : new Mage(name1);

        scanner.nextLine(); // consume newline

        // Player 2
        System.out.print("Enter name for Player 2: ");
        String name2 = scanner.nextLine();
        System.out.print("Choose class (1 = Warrior, 2 = Mage): ");
        int class2 = scanner.nextInt();
        Character player2 = (class2 == 1) ? new Warrior(name2) : new Mage(name2);

        System.out.println("\n=== Battle Start! ===");

        for (int turn = 1; turn <= 5; turn++) {
            System.out.println("\n--- Turn " + turn + " ---");
            player1.attack(player2);
            if (player2.getHealth() <= 0) break;

            player2.attack(player1);
            if (player1.getHealth() <= 0) break;

            player1.displayStats();
            player2.displayStats();
        }

        System.out.println("\n=== Battle Over ===");
        if (player1.getHealth() > player2.getHealth()) {
            System.out.println(player1.getName() + " wins!");
        } else if (player2.getHealth() > player1.getHealth()) {
            System.out.println(player2.getName() + " wins!");
        } else {
            System.out.println("It's a draw!");
        }

        scanner.close();
    }
}
