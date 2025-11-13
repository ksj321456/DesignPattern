package template_method.ex;

public class Main {

    public static void main(String[] args) {
        AbstractTemplate templateA = new ImplementationA();
        templateA.templateMethod();
    }
}
