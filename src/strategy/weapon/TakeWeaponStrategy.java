package strategy.weapon;

public class TakeWeaponStrategy {

    private Weapon weapon;

    public void setWeapon(Weapon weapon) {
        this.weapon = weapon;
    }

    public void attack() {
        this.weapon.offensive();
    }
}
