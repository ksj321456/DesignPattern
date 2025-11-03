import Singleton.Singleton;

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println(Singleton.getInstance());
            }
        });
        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 10; i++) {
                System.out.println(Singleton.getInstance());
            }
        });
        t1.start();
        t2.start();
    }
}