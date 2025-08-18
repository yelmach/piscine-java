public class Sorcerer extends Character implements Healer {
    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    @Override
    public void takeDamage(int damage) {
        int minus = getCurrentHealth() - damage;
        setCurrentHealth(Math.max(minus, 0));
    }

    @Override
    public void attack(Character target) {
        heal(this);
        target.takeDamage(10);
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