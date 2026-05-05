package jaavaprogramseries;

public class stringreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// reverse srting using concanate
		String str ="sapnasingh";
		String rev="";
		/*int len= str.length();
		for(int i=len-1;i>=0;i--) {
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);*/
		
		char a[]=str.toCharArray();
		int len =a.length;
		for(int i=len-1;i>=0;i--) {
			rev=rev+a[i];
		}
		System.out.println(rev);

	}

}
