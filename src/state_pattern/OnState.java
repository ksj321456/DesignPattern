package state_pattern;

public class OnState implements PowerState {

    private OnState() {}

    private static class SingleInstaceHolder {
        private static final OnState INSTANCE = new OnState();
    }

    public static OnState getInstance() {
        return SingleInstaceHolder.INSTANCE;
    }

    @Override
    public void powerPushButton(LaptopContext cxt) {
        System.out.println("노트북 전원 OFF");
        cxt.changeState(new OffState());
    }

    @Override
    public void typebuttonPush() {
        System.out.println("키 입력");
    }

    @Override
    public String toString() {
        return "노트북이 전원 ON인 상태입니다.";
    }
}
