package S_JavaCodes;

import java.util.HashMap;

public class CharReapete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "abbbscdffghi";
		HashMap <Character,Integer> charcount= new  HashMap <Character,Integer>();
		for(char ch : s.toCharArray()) {
			charcount.put(ch, charcount.getOrDefault(ch, 0)+1);
		}
		System.out.println(charcount);
		

	}

}
