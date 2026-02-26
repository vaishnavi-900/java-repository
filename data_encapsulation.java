import java.util.Scanner;

class student {
    int id;
    private String name;
    private float fee;

    public void setId(int id2) {
        this.id = id2;
    }

    public void setName(String name2) {
        this.name = name2;
    }

    public void setFee(float fee2) {
        this.fee = fee2;
    }

    public void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Fee: " + fee);

    }
}

public class data_encapsulation {
    public static void main(String[] args) {
        student s1 = new student();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter student id:");
        int id1 = sc.nextInt();
        System.out.println("Enter student name:");
        String name1 = sc.next();
        System.out.println("Enter student fee:");
        float fee1 = sc.nextFloat();

        s1.setId(id1);
        s1.setName(name1);
        s1.setFee(fee1);
        s1.display();
    }
}
