package prototype;

public class Main {
    public static void main(String[] args) {

        GameCharacter prototype =
                new GameCharacter("Orc", 100, 15, "Axe");

        GameCharacter enemy1 =
                (GameCharacter) prototype.clone();
        enemy1.setHealth(120);

        GameCharacter enemy2 =
                (GameCharacter) prototype.clone();
        enemy2.setDamage(25);

        prototype.showInfo();
        enemy1.showInfo();
        enemy2.showInfo();
    }
}
    