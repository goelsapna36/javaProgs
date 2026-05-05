package selfProgramCode;

public class PelendromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//.pelandrom strig
		String str = "madam";
		String rev="";
		String orginal=str;
		
		for(int i =str.length()-1;i>0;i--) {
			rev=rev+ str.charAt(i);
			
		}
		if(orginal.equals(rev)) {
			System.out.println("string is pendrom");
		}else {
			System.out.println("string not pendrom");
		}

	}

}
