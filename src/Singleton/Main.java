package Singleton;

public class Main {
    public static void main(String[] args) {
        EagerSingleton instance = EagerSingleton.getInstance();
        EagerSingleton instance2 = EagerSingleton.getInstance();

        if (instance == instance2) {
            System.out.println("yeah");
        }
    }
}
