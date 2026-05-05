package S_JavaCodes;

public class reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=1234;
		/*int rev=0;
		while(n!=0) {
			rev=rev*10 + n %10;
			n= n/10;
			
			
		}
		//secound approch
		StringBuffer sb = new StringBuffer(String.valueOf(n));
		StringBuffer rev = sb.reverse();*/
		
		StringBuilder sbl= new StringBuilder();
		sbl.append(n);
		StringBuilder rev = sbl.reverse();
		
        System.out.println("Reversed number: " + rev);

		
	}

}
