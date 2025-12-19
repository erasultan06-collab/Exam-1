package prototype;

public class GameCharacter implements Prototype {

    private String type;
    private int health;
    private int damage;
    private String weapon;

    public GameCharacter(String type, int health, int damage, String weapon) {
        this.type = type;
        this.health = health;
        this.damage = damage;
        this.weapon = weapon;
    }

    @Override
    public Prototype clone() {
        return new GameCharacter(type, health, damage, weapon);
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public void showInfo() {
        System.out.println(
                "Type: " + type +
                        ", Health: " + health +
                        ", Damage: " + damage +
                        ", Weapon: " + weapon
        );
    }
}
