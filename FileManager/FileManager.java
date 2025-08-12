import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {
    public static void createFile(String fileName, String content) throws IOException {
        File file = new File(fileName);

        file.createNewFile();

        try (FileWriter writer = new FileWriter(file)) {
            writer.write(content);
        }
    }

    public static String getContentFile(String fileName) throws IOException {
        File file = new File(fileName);
        StringBuilder content = new StringBuilder();

        try (FileReader reader = new FileReader(file)) {
            char[] buffer = new char[1024];
            int byteRead;

            while ((byteRead = reader.read(buffer)) != -1) {
                content.append(buffer, 0, byteRead);
            }
        }

        return content.toString();
    }

    public static void deleteFile(String fileName) {
        new File(fileName).delete();
    }
}