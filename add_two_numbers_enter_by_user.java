import java.util.*;

class add {
    public int sum(int x, int y) {
        int z = x + y;
        return z;
    }
}

public class add_two_numbers_enter_by_user {
    public static void main(String a[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1st num");
        int one = sc.nextInt();
        System.out.println("2nd num");
        int two = sc.nextInt();

        add ad = new add();
        int result = ad.sum(one, two);
        System.out.println("Sum is: " + result);

    }
}
