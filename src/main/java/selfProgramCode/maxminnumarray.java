package selfProgramCode;

public class maxminnumarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//maxim and minimum  in array
		int arr []= {2,3,45,43,24};
		int max =arr [0];
		int min =arr [0];
		for(int i =0;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println("meximum number"+max);
		System.out.println("minimum number"+min);


	}

}
