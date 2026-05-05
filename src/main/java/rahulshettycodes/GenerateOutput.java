package rahulshettycodes;

public class GenerateOutput {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Question 13: Write a Java Program to generate Output 
		//"aabbbcccc" with the input "a2b3c4"
		
		String input = "a2b3c4";
        String result = "";
        for(int i=0;i<input.length();i=i+2) {
        	char later= input.charAt(i);
        	int n= input.charAt(i+1)-'0';
        	  for (int j = 0; j < n; j++) {
                  result = result + later;
              }
          }

          System.out.println(result);
        	
        }

	}


