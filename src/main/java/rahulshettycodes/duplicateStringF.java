package rahulshettycodes;

import java.util.HashSet;

public class duplicateStringF {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        String str = "automation";
        HashSet<Character> set = new HashSet<>();
       for(char ch:str.toCharArray()) {
    	   if(!set.add(ch)) {
    		   System.out.println(ch);
        		
        	}
        }

	}

}
