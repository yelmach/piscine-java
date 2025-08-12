import java.io.*;
import java.util.Arrays;

public class Capitalize {
    public static void capitalize(String[] args) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(args[0]));
                BufferedWriter writer = new BufferedWriter(new FileWriter(args[1]))) {

            String line = new String();
            boolean isFirstLine = true;
            while ((line = reader.readLine()) != null) {
                String processed = processLine(line);

                if (!isFirstLine) {
                    writer.newLine();
                }

                writer.write(processed);
                isFirstLine = false;
            }
        }
    }

    private static String processLine(String line) {
        StringBuilder result = new StringBuilder();

        for (String word : line.trim().replaceAll("\\s+", " ").split(" ")) {
            result.append(word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase());
            result.append(" ");
        }

        return result.toString().trim();
    }
}