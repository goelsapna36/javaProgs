package rahulshettycodes;

public class FibonecciSerise {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		int a=0;
		int b=1;
		for(int i=2;i<n;i++) {
			int c= a+b;
			
			a=b;
			b=c;
			System.out.print(c+" ");
		}
	}
}
