public class Sorcerer extends Character implements Healer {
    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character ch) {
        ch.setCurrentHealth(Math.min(ch.getCurrentHealth() + healCapacity, ch.getMaxHealth()));
    }

    @Override
    public String toString() {
       if (getCurrentHealth() != 0) {
            return String.format("%s is a sorcerer with %d HP. It can heal %d HP.", getName(), getCurrentHealth(), healCapacity);
        } else {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP.", getName(), healCapacity);
        } 
    }
}