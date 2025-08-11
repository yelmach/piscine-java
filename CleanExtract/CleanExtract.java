import java.util.ArrayList;
import java.util.Arrays;

public class CleanExtract {
    public static String extract(String s) {
        ArrayList<String> res = new ArrayList<>();

        for (String subStr : s.split("\\|")) {
            subStr = subStr.trim();

            if (subStr.contains(".")) {
                handle_dot(subStr, res);
            } else {
                if (!subStr.isEmpty()) {
                    res.add(subStr);
                }
            }
        }

        return String.join(" ", res);
    }

    private static void handle_dot(String subStr, ArrayList<String> res) {
        int first = subStr.indexOf('.');
        int last = subStr.lastIndexOf('.');

        String sub = "";
        if (first != -1 && last != -1 && last > first) {
            sub = subStr.substring(first + 1, last).trim();
        } else if (last == first) {
            sub = subStr.substring(first + 1).trim();
        }

        if (!sub.isEmpty()) {
            res.add(sub);
        }
    }
}