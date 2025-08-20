import java.util.List;

public class ExerciseRunner {
    public static void main(String[] args) {
        System.out.println(ListSearchIndex.findLastIndex(List.of(), 89));
        System.out.println(ListSearchIndex.findFirstIndex(List.of(), 89));
        System.out.println(ListSearchIndex.findAllIndexes(List.of(1, 2 ,3), 89).toString());
    }
}