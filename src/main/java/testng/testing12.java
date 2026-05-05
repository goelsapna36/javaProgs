package testng;

public class testing12 {
	public static void main(String args[])
	{
		
		int num= 1;
		int row = 4;
		for(int i=1;i<=row;i++) {
			for(int j =1;j<=i;j++) {
				System.out.print(num+" ");
				num++;
			if(num==10) {
				num=0;
				
			}
		}System.out.println();
	}
	}}

	