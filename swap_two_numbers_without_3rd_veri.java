public class swap_two_numbers_without_3rd_veri {
    public static void main(String a[]) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.print("1st:"); // 10
        int one = sc.nextInt();
        System.out.print("2nd:"); // 20
        int two = sc.nextInt();

        one = one + two; // 30
        two = one - two; // 10
        one = one - two; // 20

        System.out.println("After Swap:");
        System.out.println("1st:" + one);
        System.out.println("2nd:" + two);
    }
}
