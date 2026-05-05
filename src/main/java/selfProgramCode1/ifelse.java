package selfProgramCode1;

import java.util.Scanner;

public class ifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//1. Check if a number is positive, negative, or zero

	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your number");
		int a = sc.nextInt();
		if(a>0) {
			System.out.println("Postive");
			
		}else if (a<0){
			System.out.println("negitive");
		}else {
			System.out.println("zero");
		}

	}

}
