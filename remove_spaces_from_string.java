public class remove_spaces_from_string {
    public static void main(String[] args) {
        String str = "Hello World! Welcome to Java Programming.";
        String stringWithoutSpaces = str.replaceAll(" ", "");
        System.out.println("Original String: " + str);
        System.out.println("String without spaces: " + stringWithoutSpaces);

        String result = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                result = result + str.charAt(i);
            }
        }
        System.out.println("String without spaces (manual method): " + result);
    }
}
