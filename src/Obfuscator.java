// Файл: Obfuscator.java
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

public class Obfuscator {
    private static final Random random = new Random();
    private static final Map<String, String> name = new HashMap<>();
    private static int counter = 0;

    public static void obfuscateFile(String inputFile, String outputFile) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(inputFile)));
        String text = obfuscateCode(content);

        try (PrintWriter out = new PrintWriter(outputFile)) {
            out.println(text);
        }
    }

    private static String obfuscateCode(String code) {
        // Удаляем комментарии
        code = code.replaceAll("//.*", "");
        code = code.replaceAll("/\\*.*?\\*/", "");

        // Обфускация имен классов, методов, переменных
        code = obfuscatefiers(code);

        // Добавление мёртвого кода
        code = insertDeadCode(code);

        // Разбиение строк
        code = litStrings(code);

        // Добавление избыточных операций
        code = addOperations(code);

        return code;
    }

    private static String obfuscatefiers(String code) {
        // Находим все идентификаторы
        String[] words = code.split("[\\s\\n\\t\\[\\](){},.;=+-/\\\\*]+");
        Set<String> identifiers = new HashSet<>();

        for (String word : words) {
            if (word.matches("[a-zA-Z_][a-zA-Z0-9_]*") &&
                    !isKeyword(word) &&
                    word.length() > 2) {
                identifiers.add(word);
            }
        }

        // Заменяем идентификаторы
        for (String identifier : identifiers) {
            if (!name.containsKey(identifier)) {
                name.put(identifier, generateObfuscatedName());
            }
            code = code.replaceAll("\\b" + identifier + "\\b", name.get(identifier));
        }

        return code;
    }

    private static boolean isKeyword(String word) {
        String[] keywords = {"public", "private", "class", "static", "void", "main",
                "String", "int", "boolean", "if", "else", "for", "while",
                "try", "catch", "throw", "throws", "new", "return", "extends"};
        return Arrays.asList(keywords).contains(word);
    }

    private static String generateObfuscatedName() {
        return "var" + (counter++);
    }

    private static String insertDeadCode(String code) {
        StringBuilder sb = new StringBuilder(code);

        // Вставляем мёртвый код после открывающих фигурных скобок
        int index = sb.indexOf("{");
        while (index != -1) {
            String deadCode = "// Мёртвый код  int deadVar" + random.nextInt(1000) +
                    " = " + random.nextInt(1000) + ";\n" +
                    "for(int i = 0; i < " + random.nextInt(10) + "; i++) { " +
                    "deadVar" + random.nextInt(1000) + " += i * 0; }\n";

            sb.insert(index + 1, deadCode);
            index = sb.indexOf("{", index + deadCode.length() + 1);
        }

        return sb.toString();
    }

    private static String litStrings(String code) {
        // Разбиваем строку "Торпедо" на части
        code = code.replace("\"Торпедо\"", "\"То\" + \"рпе\" + \"до\"");

        // Разбиваем другие длинные строки
        code = code.replace("\"Вы ввели команду \"", "\"Вы ввели \" + \"команду \"");
        code = code.replace("\" Вы не являетесь фанатом ХК Торпедо\"",
                "\" Вы не \" + \"являетесь \" + \"фанатом \" + \"ХК Торпедо\"");

        return code;
    }

    private static String addOperations(String code) {
        // Добавляем избыточные операции в main метод
        if (code.contains("public static void main")) {
            String redundantCode = "// Избыточные операции" +
                    "int redundant" + random.nextInt(100) + " = 0;" +
                    "for(int j = 0; j < " + (random.nextInt(50) + 10) + "; j++) {" +
                    "    redundant" + random.nextInt(100) + " += j * 0;" +
                    "}";

            int mainStart = code.indexOf("public static void main");
            int braceIndex = code.indexOf("{", mainStart);
            if (braceIndex != -1) {
                code = code.substring(0, braceIndex + 1) + redundantCode +
                        code.substring(braceIndex + 1);
            }
        }
        return code;
    }
}