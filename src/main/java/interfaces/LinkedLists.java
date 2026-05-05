package interfaces;

import java.util.LinkedList;

public class LinkedLists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		LinkedList<Integer> ls = new LinkedList<>();
		ls.add(43);
		ls.add(3);
		ls.add(67);
		ls.add(78);
		//System.out.println(ls)
//poll m kam first element ko remove krta  peek m first element check krta h
		
	    System.out.println(ls.poll());
	    System.out.println(ls);
	    ls.push(90);
	    ls.push(8);
	    ls.offer(99);
	    
	    System.out.println(ls);
//		
//		ls.removeFirst();
//		
//		
//		ls.peek();
//		System.out.println(ls.poll()); // 1
//
//		System.out.println(ls);

	}

}
