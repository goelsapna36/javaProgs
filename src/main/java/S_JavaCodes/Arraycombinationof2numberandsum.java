package S_JavaCodes;

public class Arraycombinationof2numberandsum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {1,2,3,10,5,9,6};
		int sum=15;
		for(int i =0;i<arr.length;i++) {
			for(int j=1+1;j<arr.length;j++) {
				if(arr[i]+arr[j]==sum) {
					System.out.println(arr[i]+" ,"+arr[j]);

				}
			}
		}
		
	}

}
