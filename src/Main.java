import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            String inputFile = "src/Original.java";
            String outputFile = "obfuscated.java";

            System.out.println("Начало обфускации");
            Obfuscator.obfuscateFile(inputFile, outputFile);
            System.out.println("Обфускация завершена, pезультат в файле: " + outputFile);

            // работa оригинального кода
            System.out.println("Работа оригинального кода");
            Original.main(new String[]{});

        } catch (IOException e) {
            System.err.println("Ошибка при обфускации: " + e.getMessage());
        }
    }
}