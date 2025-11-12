package Singleton;

public class LazyHolder {

    private LazyHolder() {}

    private static class LazyHolderInstance {
        private static final LazyHolder INSTANCE = new LazyHolder();
    }

    public static LazyHolder getInstance() {
        return LazyHolderInstance.INSTANCE;
    }
}
