package rahulshettycodes;

import java.util.ArrayList;
import java.util.Collections;

public class MaxMinArraylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
      int max = Collections.max(list);
      int min = Collections.min(list);
      System.out.println(max);
      System.out.println(min);


	}

}
