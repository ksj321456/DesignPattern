package Singleton;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {
        LazySingleton[] singletons = new LazySingleton[100];

        ExecutorService executorService = Executors.newCachedThreadPool();

        for (int i = 0; i < 100; i++) {
            final int num = i;

            executorService.submit(() -> {
                singletons[num] = LazySingleton.getInstance();
            });
        }

        executorService.shutdown();

        for (int i = 0; i < 10; i++) {
            System.out.println(singletons[i]);
        }
    }
}
