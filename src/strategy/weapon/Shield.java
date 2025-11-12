package strategy.weapon;

public class Shield implements Weapon {
    @Override
    public void offensive() {
        System.out.println("방패로 밀치기");
    }
}
