package strategy.robot;

public class User {

    public static void main(String[] args) {
        Robot robot = new Robot();

        robot.setMoveStrategy(new Walk());
        robot.setTranslateStrategy(new Korean());
        robot.move();
        robot.translate();

        robot.setMoveStrategy(new Run());
        robot.setTranslateStrategy(new Japanese());
        robot.move();
        robot.translate();
    }
}
