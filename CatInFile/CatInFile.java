import java.io.*;

public class CatInFile {
    public static void cat(String[] args) throws IOException {
        if (args.length != 1) {
            return;
        }

        try (FileOutputStream out = new FileOutputStream(args[0])) {
            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = System.in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        }
    }
}