package S_JavaCodes;

public class Testchanning {

    int a, b;   // instance variables

    // No-argument constructor
    public Testchanning() {
        this(10, 20);   // calls parameterized constructor
        System.out.println("No-arg constructor");
    }

    // Parameterized constructor
    public Testchanning(int x, int y) {
        a = x;
        b = y;
        System.out.println("Parameterized constructor");
    }

    public static void main(String[] args) {
        Testchanning t = new Testchanning();
        System.out.println(t.a + ", " + t.b);
    }
}
