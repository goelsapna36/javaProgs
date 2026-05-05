package interfaces;


class A{
	int a=90;
	
}
class B extends A {
    int a = 80;  // B class variable

    void show(int a) {  // method parameter
        System.out.println(a + " this is printed from object which you provide at the object creation");
        System.out.println(this.a + " this refers to B class variable");
        System.out.println(super.a + " this is printed from parent class A");
    }
}

public class superkeyword {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B b= new B();
		b.show(70);
	}

}
