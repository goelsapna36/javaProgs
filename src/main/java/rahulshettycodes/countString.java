package rahulshettycodes;

public class countString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Sapna sing s";
		int count =0;
		char ch[]=str.toCharArray();
		for(int i =0;i<str.length();i++) {
			if(str.charAt(i) != ' ') {
				count++;
			}
		}
		
		
//		int counts=str.length() ;
	System.out.println(count);
//		

	}

}
