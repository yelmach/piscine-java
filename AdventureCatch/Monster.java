public class Monster extends Character {
    public Monster(String name, int maxHealth, Weapon weapon) {
        super(name, maxHealth, weapon);
    }

    @Override
    public void takeDamage(int damage) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }

        int minus = getCurrentHealth() - (int) Math.floor(damage * 0.8);
        setCurrentHealth(Math.max(minus, 0));

    }

    @Override
    public void attack(Character target) throws DeadCharacterException {
        if (getCurrentHealth() == 0) {
            throw new DeadCharacterException(this);
        }

        int damage = 7;
        if (getWeapon() != null) {
            damage = getWeapon().getDamage();
        }

        target.takeDamage(damage);
    }

    @Override
    public String toString() {
        if (getCurrentHealth() == 0) {
            return String.format("%s is a monster and is dead. He has the weapon %s", getName(), getWeapon().toString());
        } else {
            return String.format("%s is a monster with %d HP. He has the weapon %s", getName(), getCurrentHealth(), getWeapon().toString());
        }
    }
}