import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

public class SortList {

    public static List<Integer> sort(List<Integer> list) {
        if (list == null) {
            return List.of();
        }

        List<Integer> mutList = new ArrayList<>(list);
        mutList.sort(null);
        return mutList;
    }

    public static List<Integer> sortReverse(List<Integer> list) {
        if (list == null) {
            return List.of();
        }
        
        List<Integer> mutList = new ArrayList<>(list);
        mutList.sort(Comparator.reverseOrder());
        return mutList;
    }
}