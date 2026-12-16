public class Warrior {

    private String name;
    private String army;
    private int health;
    private int strength;
    private int defense;
    private int honor;
    private boolean defending;

    public Warrior(String name, String army, int strength, int defense) {
        this.name = name;
        this.army = army;
        this.strength = strength;
        this.defense = defense;
        this.health = 100;
        this.honor = 0;
        this.defending = false;
    }

    public String getName() {
        return name;
    }

    public String getArmy() {
        return army;
    }

    public int getHealth() {
        return health;
    }

    public int getStrength() {
        return strength;
    }

    public int getDefense() {
        return defense;
    }

    public int getHonor() {
        return honor;
    }

    public void addHonor(int points) {
        honor = honor + points;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void defend() {
        defending = true;
        System.out.println(name + " raises the shield.");
    }

    public void stopDefending() {
        defending = false;
    }

    public void restoreHealth() {
        health = 100;
        defending = false;
    }

    public void attack(Warrior enemy) {
        int damage = (int) (Math.random() * strength) + 1;

        if (enemy.defending) {
            damage = damage - enemy.defense;

            if (damage < 0) {
                damage = 0;
            }

            System.out.println(enemy.name + " blocks part of the blow!");
        }

        enemy.health = enemy.health - damage;

        if (enemy.health < 0) {
            enemy.health = 0;
        }

        System.out.println(name + " attacks " + enemy.name + " and deals " + damage + " damage.");
    }
}
