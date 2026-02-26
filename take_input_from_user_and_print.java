import java.util.*;

public class take_input_from_user_and_print {
    public static void main(String a[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your name:");
        String name = sc.nextLine();
        System.out.println("name:" + name);

        System.out.print("age:");
        int age = sc.nextInt();
        System.out.println("age:" + age);

        System.out.println("NAME:" + name + "   AGE:" + age);
    }
}
