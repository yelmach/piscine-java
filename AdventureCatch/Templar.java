public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;

    public Templar(String name, int maxHealth, int healCapacity, int shield, Weapon weapon) {
        super(name, maxHealth, weapon);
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
    public void takeDamage(int damage) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }

        int minus = getCurrentHealth() - damage + shield;
        setCurrentHealth(Math.max(minus, 0));
    }

    @Override
    public void attack(Character target) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }

        int damage = 6;
        if (getWeapon() != null) {
            damage = getWeapon().getDamage();
        }

        heal(this);
        target.takeDamage(damage);
    }

    public void heal(Character ch) throws DeadCharacterException {
        if (ch.getCurrentHealth() == 0) {
            throw new DeadCharacterException(ch);
        }
        
        ch.setCurrentHealth(Math.min(ch.getCurrentHealth() + healCapacity, ch.getMaxHealth()));
    }

    @Override
    public String toString() {
       if (getCurrentHealth() != 0) {
            return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d. He has the weapon %s",
                getName(), getCurrentHealth(), healCapacity, shield, getWeapon().toString());
        } else {
            return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP. He has the weapon %s",
                getName(), shield, healCapacity, getWeapon().toString());
        } 
    }
}
