package template_method.ex;

public abstract class AbstractTemplate {

    public final void templateMethod() {
        step1();
        step2();
        if (hook()) {

        }
        step3();
    }

    boolean hook() {
        return true;
    }

    protected abstract void step1();
    protected abstract void step2();
    protected abstract void step3();
}
