class addition {
    int ab;

    public int add(int c, int d) {
        ab = c + d;
        System.out.println("addition:" + ab);
        return ab;
    }
}

public class classdemo {
    public static void main(String s[]) {
        int a = 10;
        int b = 20;
        addition abcd = new addition();
        abcd.add(a, b);

    }
}
