import java.io.File;
import java.util.LinkedList;
import java.util.Queue;

public class FileSearch {
    public static String searchFile(String fileName) {
        File mainDir = new File("documents");

        LinkedList<File> queue = new LinkedList<>();
        queue.add(mainDir);

        while (!queue.isEmpty()) {
            File dir = queue.poll();

            File[] entries = dir.listFiles();

            for (File entry : entries) {
                if (entry.isDirectory()) {
                    queue.add(entry);
                } else if (entry.getName().equals(fileName)) {
                    return entry.getPath();
                }
            }
        }

        return "makayen walo";
    }
}