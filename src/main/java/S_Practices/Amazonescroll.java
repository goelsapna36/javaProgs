package S_Practices;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Amazonescroll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n =1234;
		int rev=0;
		 while (n!=0) {
			 int d= n %4;
			 rev=rev*10+d;
			 n=n/10;
		 }
		 System.out.println(rev);
		
}}