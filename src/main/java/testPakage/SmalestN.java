package testPakage;

public class SmalestN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr []= {2,34,54,34};
		int small =arr [0];
		for(int i =0;i<arr.length;i++) {
			if(arr[i]<small) {
				small=arr[i];
			}
		}
		System.out.println("Smelest number"+small);

	}

}
