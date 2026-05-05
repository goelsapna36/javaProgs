package selfProgramCode;

public class oddEvenInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr []= {4,3,2,8,9,6,7,0,1,6};
		for (int num : arr) {
			if(num%2==0) {
				System.out.println(num+ " :even");
			}else {
				System.out.println(num+  " : odd");
			}
			
		}
		

	}

}
