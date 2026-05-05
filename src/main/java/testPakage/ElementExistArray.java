package testPakage;

public class ElementExistArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	

		        int arr[] = {10, 20, 30, 40, 50};
		        int target = 30;

		        boolean found = false;   // flag variable

		        // for-each loop, easy way
		        for (int num : arr) {
		            if (num == target) {
		                found = true;   // element mil gaya
		            }
		        }

		        // check flag
		        if (found) {
		            System.out.println("Element exists in the array");
		        } else {
		            System.out.println("Element does NOT exist in the array");
		        }
		    }
		}



