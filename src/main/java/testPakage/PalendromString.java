package testPakage;

public class PalendromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stubST
		String str = "madam";
		String rev="";
		for(int i =str.length()-1;i>=0;i--) {
			
			rev=rev+str.charAt(i);
			
		}
		System.out.println(rev);
		
		if(str.equals(rev)) {
			System.out.println("pelendrom");
		}else {
			System.out.println("not palendrom");
		}

	}

}
