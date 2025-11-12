package strategy.robot;

public class Robot {

    private MoveStrategy moveStrategy;
    private TranslateStrategy translateStrategy;

    public void setMoveStrategy(MoveStrategy moveStrategy) {
        this.moveStrategy = moveStrategy;
    }

    public void setTranslateStrategy(TranslateStrategy translateStrategy) {
        this.translateStrategy = translateStrategy;
    }

    public void move() {
        this.moveStrategy.move();
    }

    public void translate() {
        this.translateStrategy.translate();
    }
}
