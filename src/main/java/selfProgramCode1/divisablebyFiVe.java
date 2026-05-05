package selfProgramCode1;

import java.util.Scanner;

public class divisablebyFiVe {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		/5. Check if a number is divisible by 5
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your number");
		int a = sc.nextInt();
		if(a%5==0) {
			System.out.println("divisable");
		}else {
			System.out.println("not divisiable by ");
		}
		
		

	}

}
