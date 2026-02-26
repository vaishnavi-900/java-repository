import java.util.Scanner;

public class large_from_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number 1:");
        int num1 = sc.nextInt();

        System.out.print("enter number 2:");
        int num2 = sc.nextInt();

        if (num1 > num2) {
            System.out.println("num " + num1 + " is greater...");
        } else if (num1 < num2) {
            System.out.println("num " + num2 + " is greater...");
        } else {
            System.out.println("both are equal");
        }
    }
}
