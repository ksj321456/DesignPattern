package template_method.file_read;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public abstract class FileProcessor {

    private String path;

    public FileProcessor(String path) {
        this.path = path;
    }

    public final int process() {
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            int result = getResult();
            String line = null;

            while ((line = br.readLine()) != null) {
                result = calculate(result, Integer.parseInt(line));
            }
            return result;

        } catch (IOException e) {
            throw new IllegalArgumentException(path + "에 해당하는 파일 없음.");
        }
    }

    protected abstract int calculate(int result, int number);
    protected abstract int getResult();
}
