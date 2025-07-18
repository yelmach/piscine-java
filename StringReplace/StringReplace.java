package StringReplace;

public class StringReplace {
    public static String replace(String s, Object target, Object replacement) {
        return s.replace(target.toString(), replacement.toString());
    }
}
