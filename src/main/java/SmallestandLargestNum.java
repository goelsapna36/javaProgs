
public class SmallestandLargestNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int numbers[]= {-23,43,-88,88898};
		int smallest=numbers[0];
		int Largest=numbers[0];
		for(int i =1;i<numbers.length;i++) {
			if(numbers[i]>Largest) {
				Largest=numbers[i];
				
			}else if (numbers[i]>Largest) {
				Largest=numbers[i];
				
			}
			
		}
		System.out.println(Largest);
		System.out.println(smallest);

		
		

	}

}
