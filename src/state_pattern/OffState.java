package state_pattern;

public class OffState implements PowerState {
    @Override
    public void powerPushButton(LaptopContext cxt) {
        System.out.println("노트북 전원 ON");
        cxt.changeState(OnState.getInstance());
    }

    @Override
    public void typebuttonPush() {
        throw new IllegalStateException("노트북이 OFF인 상태");
    }

    @Override
    public String toString() {
        return "노트북이 전원 OFF인 상태입니다.";
    }
}
