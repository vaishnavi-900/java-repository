
class Student {
    int id;
    String name;

    Student() {
        id = 10;
        name = "John";
        System.out.println("Default constructor called");
    }

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        System.out.println("Parameterized constructor called");
    }

    Student(Student ref) {
        this.id = ref.id;
        this.name = ref.name;
        System.out.println("Copy constructor called");
    }
}

public class constructor_code {
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println("ID: " + s.id + ", Name: " + s.name);
        Student s1 = new Student(20, "Alice");
        System.out.println("ID: " + s1.id + ", Name: " + s1.name);
        Student s2 = new Student(s1);
        System.out.println("ID: " + s2.id + ", Name: " + s2.name);
    }
}
