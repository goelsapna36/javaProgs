package selfProgramCode;

public class COUNTSTRINGNUM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//count the words in string
		String str= " sapna how are you ";
		
		  String[] words = str.trim().split("\\s+");
		  int c = words.length;
			
		  System.out.println(c);


}}
