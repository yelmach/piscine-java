public class Palindrome {
    public static boolean isPalindrome(String s) {
        if (s.isEmpty()) {
            return true;
        }

        if (s == null) {
            return false;
        }

        String rev = new StringBuilder(s).reverse().toString();
        return s.toLowerCase().equals(rev.toLowerCase());
    }
}