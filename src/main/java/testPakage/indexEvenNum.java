package testPakage;

public class indexEvenNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int arr[] = {10, 20, 30, 40, 50};

		int sum = 0;
		for(int i = 0; i < arr.length; i++){
		    if(i % 2 == 0){ // even index
		        sum += arr[i];
		    }
		}
		System.out.println("Sum of even-index elements: " + sum);


	}

}
