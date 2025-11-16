package state_pattern;

public class Client {

    public static void main(String[] args) {
        LaptopContext laptop = new LaptopContext();
        laptop.currentStatePrint();

        laptop.powerButtonPush();
        laptop.currentStatePrint();
        laptop.typebuttonPush();

        laptop.setSavingState();
        laptop.currentStatePrint();

        laptop.powerButtonPush();
        laptop.currentStatePrint();

        laptop.powerButtonPush();
        laptop.currentStatePrint();
    }
}
