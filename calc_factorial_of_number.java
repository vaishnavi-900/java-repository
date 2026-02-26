import java.util.Scanner;

public class calc_factorial_of_number {

    public static void main(String[] args) {
        // 5!=4*3*2*1
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number N: ");
        int n = sc.nextInt();
        for (int i = n - 1; i >= 1; i--) {
            n = n * i;
        }
        System.out.println("Factorial of the given number is: " + n);
    }
}