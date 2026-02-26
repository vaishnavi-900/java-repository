import java.util.*;

class student {
    int id;
    String name;
    float fee;

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Fee: " + fee);
    }
}

public class class_and_object {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        student s1 = new student();
        System.out.println("Enter student id:");
        s1.id = sc.nextInt();
        System.out.println("Enter student name:");
        s1.name = sc.next();
        System.out.println("Enter student fee:");
        s1.fee = sc.nextFloat();
        s1.display();
    }
}
