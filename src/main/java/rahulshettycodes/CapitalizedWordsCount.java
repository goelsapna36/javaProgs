package rahulshettycodes;

public class CapitalizedWordsCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 String str = "Hello World This Is Java";

	        // Split string into words
	        String[] words = str.split(" ");
	        int cout=0;
	        for(String w:words) {
	        	if(Character.isUpperCase(w.charAt(0))){
	        		cout++;
	        		
	        	}
	        }
	        System.out.println("Number of capitalized words: " + cout);


	}

}
