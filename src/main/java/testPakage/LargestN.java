package testPakage;

public class LargestN {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr []= {2,34,54,34};
		int Larg =arr [0];
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>Larg) {
				Larg = arr[i];  // update max
				
			}
			
		}
		System.out.println("larjest number" + Larg);
		
}
}
