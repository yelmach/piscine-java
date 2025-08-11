import java.util.ArrayList;
import java.util.Arrays;

public class CleanExtract {
    public static String extract(String s) {
        ArrayList<String> res = new ArrayList<>();

        for (String sub : s.split("\\|")) {
            String trimmed = sub.trim();
            if (trimmed.isEmpty()) {
                continue;
            }

            if (!trimmed.contains(".")) {
                res.add(trimmed);
                continue;
            }

            String[] subStr = trimmed.split("\\.", -1);

            if (subStr.length == 3 || subStr.length == 2) {
                if (!subStr[1].isEmpty()) {
                    res.add(subStr[1].trim());
                }
                continue;
            }

            int first = -1;
            int last = -1;
            char[] chars = trimmed.toCharArray();

            for (int i = 0; i < chars.length; i++) {
                if (chars[i] == '.') {
                    first = i;
                    break;
                }
            }

            for (int i = chars.length - 1; i >= 0; i--) {
                if (chars[i] == '.') {
                    last = i;
                    break;
                }
            }

            if (first != -1 && last != -1 && last > first) {
                res.add(trimmed.substring(first + 1, last).trim());
            }
        }
        return String.join(" ", res);
    }
}