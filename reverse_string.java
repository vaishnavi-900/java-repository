public class reverse_string {
    /*
     * public static void main(String[] args) {
     * String original = "Hello World";
     * String reversed = new StringBuilder(original).reverse().toString();
     * System.out.println("Original: " + original);
     * System.out.println("Reversed: " + reversed);
     * }
     */
    public static void main(String[] args) {
        String str = "vaishnavi sanjay burade";
        String rev = "";
        System.out.println("string length:" + str.length());
        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }
        System.out.println("Reversed String: " + rev);
    }
}