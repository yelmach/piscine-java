public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;

    public Templar(String name, int maxHealth, int healCapacity, int shield) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public int getShield() {
        return shield;
    }

    @Override
    public void takeDamage(int damage) {
        int minus = getCurrentHealth() - damage + shield;
        setCurrentHealth(Math.max(minus, 0));
    }

    @Override
    public void attack(Character target) {
        heal(this);
        target.takeDamage(6);
    }

    public void heal(Character ch) {
        ch.setCurrentHealth(Math.min(ch.getCurrentHealth() + healCapacity, ch.getMaxHealth()));
    }

    @Override
    public String toString() {
       if (getCurrentHealth() != 0) {
            return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.", getName(), getCurrentHealth(), healCapacity, shield);
        } else {
            return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.", getName(), shield, healCapacity);
        } 
    }
}
