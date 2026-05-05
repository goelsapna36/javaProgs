package interfaces;



public class polymophisms {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		class m1{
			 void show (int a ,double b) {
				 System.out.println("show the functions");
			 }
			
			 void show(String name) {
				 System.out.println("String name");
			 }
			}
		m1 m = new m1();
		m.show("sapna");
		//m.show(23, "sapna 2");
	}

}
