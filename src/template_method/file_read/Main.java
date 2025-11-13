package template_method.file_read;

public class Main {

    public static void main(String[] args) {
        FileProcessor plus_fp = new PlusFileProcessor("C:/DesignPattern/src/template_method/file_read/numbers.txt");
        int result1 = plus_fp.process();
        System.out.println(result1);

        System.out.println("---");

        FileProcessor multiply_fp = new MultiplyFileProcessor("C:/DesignPattern/src/template_method/file_read/numbers.txt");
        int result2 = multiply_fp.process();
        System.out.println(result2);
    }
}
