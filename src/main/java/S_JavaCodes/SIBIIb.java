package S_JavaCodes;

public class SIBIIb {

    static class Example {

        // Static block
        static {
            System.out.println("Static block executed");
        }

        // Instance Initialization Block (IIB)
        {
            System.out.println("Instance block executed");
        }

        // Constructor
        Example() {
            System.out.println("Constructor executed");
        }

        public static void main(String[] args) {
            System.out.println("Main method started");

            // Creating first object
            Example obj1 = new Example();
            Example obj2= new Example();
        }
    }
}
