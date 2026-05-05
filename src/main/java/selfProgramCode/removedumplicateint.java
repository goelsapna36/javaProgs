package selfProgramCode;

import java.util.ArrayList;
import java.util.HashSet;

public class removedumplicateint {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//remove duplicate from aylist
		
		ArrayList<String> list = new ArrayList<>();
		list.add("sapna");
		list.add("riya");
		list.add("sapna");
		list.add("mahi");
		
		HashSet<String> set = new HashSet<>(list);

       ArrayList<String> result = new ArrayList<>(set);
		System.out.println(result);
		
		ArrayList<Integer> list1 = new ArrayList<>();
		list1.add(34);
		list1.add(45);
		list1.add(35);
		list1.add(34);
		list1.add(55);
		list1.add(55);
		
		HashSet set2 = new HashSet(list1);
		ArrayList result2 = new ArrayList(set2);
		System.out.println(result2);
		
	       ArrayList<Character> list2 = new ArrayList<>();
		list2.add('d');
		list2.add('f');
		list2.add('g');
		list2.add('f');
		list2.add('g');
		list2.add('d');
		list2.add('s');
		list2.add('r');
		
		HashSet <Character> set1 = new HashSet<>(list2);
		ArrayList <Character> result1 = new ArrayList<>(set1);
		System.out.println(result1);
		

	}

}
