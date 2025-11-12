package strategy.robot;

public class Korean implements TranslateStrategy{
    @Override
    public void translate() {
        System.out.println("한국어 번역");
    }
}
