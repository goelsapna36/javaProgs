package selfProgramCode;

import java.util.Scanner;

public class UseroddEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
	
		System.out.println("Enter your number");
		int a = sc.nextInt();
		
		if(a%2==0) {
			System.out.println(a + " :even number");
		}else {
			System.out.println(a + " :odd number");
		}

	}

}
