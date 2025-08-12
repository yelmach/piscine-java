import java.io.*;

public class Cat {
    public static void cat(String[] args) throws IOException {
        if (args.length != 1) {
            return;
        }

        byte[] buffer = new byte[1024];
        int bytesRead;

        try (InputStream in = new FileInputStream(args[0])) {
            while ((bytesRead = in.read(buffer)) != -1) {
                System.out.write(buffer, 0, bytesRead);
            }
        }
    }
}