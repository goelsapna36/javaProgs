package rahulshettycodes;

public class reversestring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Sapna singh";
		String temp="";
		for(int i =str.length()-1;i>=0;i--) {
			temp=temp+str.charAt(i);
		}
		System.out.println(temp);

	}

}
