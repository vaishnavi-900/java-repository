public class even_odd_numbers_array {
    public static void main(String[] args) {
        int[] arr = { 10, 15, 22, 33, 40, 55, 60 };
        System.out.println("Even numbers in the array:");
        for (int num : arr) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }
        System.out.println("Odd numbers in the array:");
        for (int num : arr) {
            if (num % 2 != 0) {
                System.out.println(num);
            }
        }
    }
}
