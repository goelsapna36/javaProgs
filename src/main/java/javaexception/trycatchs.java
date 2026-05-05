package javaexception;

public class trycatchs {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			System.out.println("this blog run in try");
		try {
			int [] number= {1,2,3};
			System.out.println(number[5]);
		}catch(Exception e) {
			//ArrayIndexOutOfBounds
			System.out.println("this 5 number not prenet in array");
			int n=10/0;
		}
	   } catch(ArithmeticException e) {
		   System.out.println("zero divide by 10 ");
	   }
		try {
	        String str = null;
	        System.out.println(str.length());
	   }catch(NullPointerException e) {
		   System.out.println("string issue pls resolve");
	}
}
}
			
		
		
	
