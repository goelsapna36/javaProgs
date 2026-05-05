package selfProgramCode;

public class AvaragesofArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,34,3,4,3,4};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		double av= sum*1.0/arr.length;
		System.out.println(av);

	}

}
