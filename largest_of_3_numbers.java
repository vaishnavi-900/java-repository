import java.util.Scanner;

public class largest_of_3_numbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter number 1:");
        int num1 = sc.nextInt();
        System.out.print("enter number 2:");
        int num2 = sc.nextInt();
        System.out.print("enter number 3:");
        int num3 = sc.nextInt();
        if (num1 >= num2 && num1 >= num3) {
            System.out.println("num " + num1 + " is largest...");
        } else if (num2 >= num1 && num2 >= num3) {
            System.out.println("num " + num2 + " is largest...");
        } else {
            System.out.println("num " + num3 + " is largest...");
        }
    }
}
