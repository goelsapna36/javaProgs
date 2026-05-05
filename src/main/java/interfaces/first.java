package interfaces;

class parents{
	void MomDad() {
		System.out.println("hello we are mom and dad");
	}
}

public class first  extends parents{
	void chile() {
		System.out.println("hello my name is chile");
		
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		parents p = new first(); //Upcasting
		p.MomDad();// Parent method OK
        ((first)p).chile();      // Downcast to use child method


		

	}

}
