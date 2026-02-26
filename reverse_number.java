public class reverse_number {
    public static void main(String[] args) {
        int num = 12345; // Example number to reverse
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10; // 5
            reversed = reversed * 10 + digit; // 5
            num = num / 10;
        }

        System.out.println("Reversed Number: " + reversed);
    }
}