import java.util.*;

public class Wedding {
    public static Map<String, String> createCouple(Set<String> first, Set<String> second) {
        String[] firstArr = first.toArray(new String[0]);
        String[] secondArr = second.toArray(new String[0]);

        Map<String, String> map = new HashMap<>();
        for (int i = 0; i < first.size(); i++) {
            map.put(firstArr[i], secondArr[i]);
        }
        return map;
    }
}