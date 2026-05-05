package testPakage;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        int arr[] = {10, 20, 30, 40, 50};
        System.out.println("orignal array");
        for(int num:arr) {
        	System.out.println(num+" ");
        }
        System.out.println("n\fter revers");
        for(int i=arr.length-1;i>=0;i--) {
        	System.out.println(arr[i]+ " ");
        }
	}
}
