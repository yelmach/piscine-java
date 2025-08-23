import java.util.*;

public class Wedding {
    public static Map<String, String> createCouple(Set<String> first, Set<String> second) {
        String[] firstArr = first.toArray(new String[0]);
        String[] secondArr = second.toArray(new String[0]);

        int len = Math.min(first.size(), second.size());
        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < len; i++) {
            map.put(firstArr[i], secondArr[i]);
        }
        return map;
    }
}