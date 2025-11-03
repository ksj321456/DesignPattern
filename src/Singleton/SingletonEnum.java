package Singleton;

public enum SingletonEnum {
    INSTANCE;

    // 필요한 필드
    private int value;

    public void setValue(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public void showMessage() {
        System.out.println("싱글톤 enum 예제: value = " + value);
    }
}
