class Demo {
    static int a = 10;
    static int b = 20;
    // String name = "vaishnavi";

    static void display(String c) {
        System.out.println("Static Variable a: " + a);
        System.out.println("Static Variable b: " + b);
        System.out.println("Name: " + c);
    }

    static void show() {
        int sum = a + b;
        System.out.println("Sum of a and b: " + sum);
    }

    void nonStaticMethod() {
        System.out.println("This is a non-static method.");
    }
}

public class static_variable_method {
    public static void main(String[] args) {
        Demo.display("vaishnavi");
        Demo.show();
        Demo demoInstance = new Demo();
        demoInstance.nonStaticMethod();
    }
}
