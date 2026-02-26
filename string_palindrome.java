public class string_palindrome {
    /*
     * public static void main(String[] args) {
     * String str = "madam";
     * String rev = "";
     * for (int i = str.length() - 1; i >= 0; i--) {
     * rev = rev + str.charAt(i);
     * }
     * if (str.equals(rev)) {
     * System.out.println(str + " is a palindrome.");
     * } else {
     * System.out.println(str + " is not a palindrome.");
     * }
     * }
     */

    public static void main(String[] args) {
        String original = "madam";
        String reversed = new StringBuilder(original).reverse().toString();
        if (original.equals(reversed)) {
            System.out.println(original + " is a palindrome.");
        } else {
            System.out.println(original + " is not a palindrome.");
        }
    }
}
