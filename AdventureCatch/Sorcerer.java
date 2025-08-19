public class Sorcerer extends Character implements Healer {
    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity, Weapon weapon) {
        super(name, maxHealth, weapon);
        this.healCapacity = healCapacity;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    @Override
    public void takeDamage(int damage) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }

        int minus = getCurrentHealth() - damage;
        setCurrentHealth(Math.max(minus, 0));
    }

    @Override
    public void attack(Character target) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }

        int damage = 10;
        if (getWeapon() != null) {
            damage = getWeapon().getDamage();
        }

        heal(this);
        target.takeDamage(damage);
    }

    public void heal(Character ch) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }
        
        ch.setCurrentHealth(Math.min(ch.getCurrentHealth() + healCapacity, ch.getMaxHealth()));
    }

    @Override
    public String toString() {
       if (getCurrentHealth() != 0) {
            return String.format("%s is a sorcerer with %d HP. It can heal %d HP. He has the weapon %s",
                getName(), getCurrentHealth(), healCapacity, getWeapon().toString());
        } else {
            return String.format("%s is a dead sorcerer. So bad, it could heal %d HP. He has the weapon %s",
                getName(), healCapacity, getWeapon().toString());
        } 
    }
}