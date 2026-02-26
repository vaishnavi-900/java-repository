import java.util.Scanner;

public class search_element_in_array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = { 5, 10, 15, 20, 25, 30 };
        System.out.println("enter target element:");
        int target = sc.nextInt();
        for (int find : arr) {
            if (find == target) {
                System.out.println("Element found: " + target);
                return;
            }
        }
        System.out.println("Element not found: " + target);
    }
}
