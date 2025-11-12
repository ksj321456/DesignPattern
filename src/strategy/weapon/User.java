package strategy.weapon;

public class User {

    public static void main(String[] args) {
        TakeWeaponStrategy hand = new TakeWeaponStrategy();

        hand.setWeapon(new Sword());
        hand.attack();

        hand.setWeapon(new Crossbow());
        hand.attack();

        hand.setWeapon(new Shield());
        hand.attack();
    }
}
