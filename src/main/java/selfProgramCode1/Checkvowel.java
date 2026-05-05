package selfProgramCode1;

import java.util.Scanner;

public class Checkvowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Check if a character is a vowel or consonant

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your number");
		char ch = sc.next().charAt(0);
		//char ch ='a';
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
			System.out.println("vowel");
		}else {
			System.out.println("constant");
		}

	}

}
