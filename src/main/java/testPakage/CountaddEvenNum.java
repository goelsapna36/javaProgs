package testPakage;

public class CountaddEvenNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int arr[] = {2, 5, 8, 11, 14, 17};
        int countEven=0;
        int countOdd=0;
        for(int i=0;i<arr.length;i++) {
        	if(arr[i] %2==0) {
        		countEven++;
        	}else {
        		countOdd++;
        		
        	}
        }
        System.out.println("number of even"+countEven);
        System.out.println("number of odd"+countOdd);


	}

}
