import java.util.*;

public class swap_two_numbers_using_3rd_veri {
    public static void main(String a[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("1st:");
        int one = sc.nextInt();
        System.out.print("2nd:");
        int two = sc.nextInt();

        System.out.println("Before Swap:");
        System.out.println("1st:" + one);
        System.out.println("2nd:" + two);

        // swapping using 3rd veri
        int temp;
        temp = one;
        one = two;
        two = temp;

        System.out.println("After Swap:");
        System.out.println("1st:" + one);
        System.out.println("2nd:" + two);
    }
}
