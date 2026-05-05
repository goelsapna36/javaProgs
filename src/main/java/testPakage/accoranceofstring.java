package testPakage;

public class accoranceofstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String strv="abcbdcbee";
		int count=0;
		char ch = 'b';
		for(int i=0;i<strv.length();i++) {
			
			if(strv.charAt(i)==ch) {
				count++;
			}
			
		}
		System.out.println("Occurrence '" + ch + "' is: " + count);


	}

}
