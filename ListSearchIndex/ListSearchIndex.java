import java.util.List;
import java.util.ArrayList;

public class ListSearchIndex {
    public static Integer findLastIndex(List<Integer> list, Integer value) {
        if (list == null) {
            return null;
        }

        int idx = list.lastIndexOf(value);
        if (idx == -1) {
            return null;
        }

        return idx;
    }

    public static Integer findFirstIndex(List<Integer> list, Integer value) {
        if (list == null) {
            return null;
        }

        int idx = list.indexOf(value);
        if (idx == -1) {
            return null;
        }

        return idx;
    }
    
    public static List<Integer> findAllIndexes(List<Integer> list, Integer value) {
        List<Integer> indexes = new ArrayList<>();
        if (list == null || list.isEmpty()) {
            return indexes;
        }
        int idx = 0;
        for (Integer item: list) {
            if (item.equals(value)) {
                indexes.add(idx);
            }
            idx++;
        }

        if (indexes.isEmpty()) {
            return null;
        }
        return indexes;
    }
}