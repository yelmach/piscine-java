import java.util.stream.*;
import java.util.*;

public class StreamMap {
    public static Integer sumOfStringLength(Stream<String> s) {
        return s.map(String::length).collect(Collectors.summingInt(Integer::intValue));
    }

    public static List<String> upperCaseAllString(Stream<String> s) {
        return s.map(String::toUpperCase).collect(Collectors.toList());
    }
    
    public static Set<Integer> uniqIntValuesGreaterThan42(Stream<Double> s) {
        return s.filter(nbr -> nbr > 42).map(Double::intValue).collect(Collectors.toSet());
    }
}