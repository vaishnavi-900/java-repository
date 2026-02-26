import java.util.*;

public class posi_neg_zero {
    public static void main(String a[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("number:");
        int num = sc.nextInt();
        if (num > 0) {
            System.out.println("positive");
        } else if (num < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

    }

}
