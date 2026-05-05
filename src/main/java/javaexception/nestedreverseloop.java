package javaexception;

public class nestedreverseloop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int rows=4;
		int  count=1;
		
		for (int i = 1; i <= rows; i++) {       // outer loop → rows
            for (int j = 1; j <= i; j++) {      // inner loop → numbers per row
                System.out.print(count + " ");  
                count++;                         // increment number
            }
            System.out.println();                // move to next line
        }
    }
}