package rahulshettycodes;

public class masis {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a Java Program to print the maximum consecutive ones in a given array.
		int[] arr = {1, 1, 0, 1, 1, 1, 0, 1};
		int maxcount =0;
		int count=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==1) {
				count++;
			}else {
				count=0;
			}
			if(count>maxcount) {
				maxcount=count;
			}
		}

        System.out.println("Maximum consecutive ones: " + maxcount);
	}

}
