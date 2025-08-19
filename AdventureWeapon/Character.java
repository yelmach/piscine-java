import java.util.*;

public abstract class Character {
    private static List<Character> allCharacters = new ArrayList<Character>();
    private final int maxHealth;
    private int currentHealth;
    private final String name;
    private Weapon weapon;

    public Character(String name, int maxHealth, Weapon weapon) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        this.name = name;
        this.weapon = weapon;
        this.allCharacters.add(this);
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    protected void setCurrentHealth(int currentHealth) {
        this.currentHealth = currentHealth;
    }

    public String getName() {
        return name;
    }

    public abstract void takeDamage(int damage);

    public abstract void attack(Character character);

    public static String printStatus() {
        StringBuilder lines = new StringBuilder("------------------------------------------\n");
        if (allCharacters.isEmpty()) {
            lines.append("Nobody's fighting right now !\n");
        } else {
            lines.append("Characters currently fighting :\n");
            for (Character character : allCharacters) {
                lines.append(String.format(" - %s%n", character.toString()));
            }
        }
        lines.append("------------------------------------------\n");
        return lines.toString();
    }

    public static Character fight(Character ch1, Character ch2) {
        while (ch1.getCurrentHealth() != 0 && ch2.getCurrentHealth() != 0) {
            ch1.attack(ch2);
            if (ch2.getCurrentHealth() == 0) {
                return ch1;
            }

            ch2.attack(ch1);
            if (ch1.getCurrentHealth() == 0) {
                return ch2;
            }
        }
        
        return null;
    }

    @Override
    public String toString() {
        if (currentHealth != 0) {
            return String.format("%s : %d/%d", name, currentHealth, maxHealth);
        } else {
            return String.format("%s : KO", name);
        }
    }
}
