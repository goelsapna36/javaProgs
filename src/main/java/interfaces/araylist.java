package interfaces;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;

public class araylist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> ar = new ArrayList<>();
		ar.add(45);
		ar.add(2);
		ar.add(54);
		ar.add(53);
		ar.add(2);
		
		System.out.println(ar.get(1));
		System.out.println(ar.getClass());
		System.out.println(ar.getFirst());
		System.out.println(ar.getLast());
		//System.out.println(ar.remove(0));
		System.out.println(ar.set(0, 23));
	
		Collections.sort(ar);
		Collections.reverse(ar);
		
		System.err.println(ar);
		LinkedHashSet<Integer> set = new LinkedHashSet<>(ar);
		System.out.println(set);
		
		//convert arraylist to array 
        Integer[] arr = ar.toArray(new Integer[0]); // Must use wrapper class Integer[]
        System.out.println(Arrays.toString(arr));  // [10, 20, 30]
        
		System.out.println(arr.getClass());

		
		
	}
}


