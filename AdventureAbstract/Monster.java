public class Monster extends Character {
    public Monster(String name, int maxHealth) {
        super(name, maxHealth);
    }

    @Override
    public void takeDamage(int damage) {
        int minus = getCurrentHealth() - (int) Math.floor(damage * 0.8);
        setCurrentHealth(Math.max(minus, 0));
    }

    @Override
    public void attack(Character target) {
        target.takeDamage(7);
    }

    @Override
    public String toString() {
        if (getCurrentHealth() == 0) {
            return String.format("%s is a monster and is dead", getName());
        } else {
            return String.format("%s is a monster with %d HP", getName(), getCurrentHealth());
        }
    }
}