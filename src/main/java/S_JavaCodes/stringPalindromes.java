package S_JavaCodes;

import java.util.Scanner;

public class stringPalindromes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc= new Scanner(System.in);
		System.out.println("enter you string");
		String str=sc.next();
		String org=str;
		String rev="";
		for(int i=str.length()-1;i>=0;i--) {
			rev= rev+str.charAt(i);
			
		}
		//System.out.println(rev);
		if(org.equals(rev)) {
			System.out.println("string is palendrom"+rev);
		}else {
			System.out.println("string not panedrom"+rev);
		}
		

	}

}
