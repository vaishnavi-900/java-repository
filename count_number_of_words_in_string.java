public class count_number_of_words_in_string {
    /*
     * public static void main(String[] args) {
     * String str = "This is a sample string with multiple words";
     * int count = 0;
     * for (int i = 0; i < str.length(); i++) {
     * if (str.charAt(i) == ' ') {
     * count++;
     * }
     * }
     * System.out.println("Number of words: " + (count + 1));
     * }
     */

    public static void main(String[] args) {
        String str = "vaishnavi sanjay burande is very talented girl she can do anything what she want and she got job soon at the end of the feb 2026 this 2026 year fulfill her all derams and goals";
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ') {
                count++;
            }
        }
        System.out.println("Number of words: " + (count + 1));
    }
}