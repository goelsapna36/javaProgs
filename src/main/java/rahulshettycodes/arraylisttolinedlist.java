package rahulshettycodes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class arraylisttolinedlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<Integer> list = new ArrayList<>();
	        list.add(10);
	        list.add(20);
	        list.add(30);
	        
	LinkedList<Integer> list1 = new LinkedList<>(list);
	System.out.println("arraylist"+list);
	System.out.println("linked"+list1);


	}

}
