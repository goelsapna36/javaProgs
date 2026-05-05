package interfaces;

public class Split {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "TEst sapna";
		String []words =s.split(" ");
		String rev="";
		
		for(String word : words ) {
			String revWord ="";
			
			for(int i=word.length()-1;i>=0;i--) {
				revWord= revWord + word.charAt(i);
				
			}
			rev=rev+revWord+ " ";
			
		}
		System.out.println(rev);

	}

}
