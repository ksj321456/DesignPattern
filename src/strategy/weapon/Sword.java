package strategy.weapon;

public class Sword implements Weapon{
    @Override
    public void offensive() {
        System.out.println("검 공격");
    }
}
