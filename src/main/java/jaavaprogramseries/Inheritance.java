package jaavaprogramseries;
// maltilevel inheritance 
class Grandfather{
	void hair() {
		System.out.println(" grandfather ");
	}
}

class Parent extends Grandfather{
	void buleEys() {
		System.out.println("child bules is ");
	}
}
 class Child extends Parent{
	void Blackeyes() {
		System.out.println("black eyes ");
	}
 }
public class Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child c = new Child();
		c.Blackeyes();
		c.buleEys();
		c.hair();
		
	   
		
		
		

	}

}
