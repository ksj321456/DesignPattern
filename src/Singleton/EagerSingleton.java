package Singleton;

public class EagerSingleton {

    private static EagerSingleton instance;

    private EagerSingleton() {}

    static {
        try {
            instance = new EagerSingleton();
        } catch (Exception e) {
            throw new RuntimeException("싱글톤 객체 생성 오류");
        }
    }

    public static EagerSingleton getInstance() {
        return instance;
    }
}
