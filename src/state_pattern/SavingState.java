package state_pattern;

public class SavingState implements PowerState{
    @Override
    public void powerPushButton(LaptopContext cxt) {
        System.out.println("노트북 전원 ON");
        cxt.changeState(OnState.getInstance());
    }

    @Override
    public void typebuttonPush() {
        throw new IllegalStateException("노트북이 절전 모드인 상태입니다.");
    }

    @Override
    public String toString() {
        return "노트북이 절전 모드인 상태입니다.";
    }
}
