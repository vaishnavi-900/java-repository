import java.util.Scanner;

public class sum_of_array_elements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        System.out.println("Enter the elements of array:");
        for (int i = 0; i < a.length; i++) {
            a[i] = sc.nextInt();
        }
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            sum = sum + a[i];
        }
        System.out.println("Sum of array elements: " + sum);

        /*
         * int[] num = { 1, 2, 3, 4, 5 };
         * int sum = 0;
         * 
         * System.out.println("length of array:" + num.length);
         * for (int i = 0; i < num.length; i++) {
         * sum = sum + num[i];
         * }
         * System.out.println("Sum of array elements: " + sum);
         */

    }
}
