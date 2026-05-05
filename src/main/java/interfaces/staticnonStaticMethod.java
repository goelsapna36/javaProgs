package interfaces;

public class staticnonStaticMethod {
	
	static void  greet() {
		System.out.println("my name is stati method");

		
	}
	
	void show() {
		System.out.println(" my name non static ");

	}
	public static void main (String args[]) {
		greet();
		
		
		staticnonStaticMethod obj = new staticnonStaticMethod();
		obj.show();
	}
		
	}
	