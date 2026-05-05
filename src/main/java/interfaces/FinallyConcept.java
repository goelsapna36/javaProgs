package interfaces;

public class FinallyConcept {

    public static void main(String[] args) {
        test(); // calling static method
    }

    public static void test() {
        try {
            System.out.println("Inside try block");
            throw new RuntimeException("test exception");
        } catch (Exception e) {
            System.out.println("Inside catch block");
        } finally {
            System.out.println("Finally block always executes");
        }
    }
}


