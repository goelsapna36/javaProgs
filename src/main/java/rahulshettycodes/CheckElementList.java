package rahulshettycodes;

import java.util.ArrayList;

public class CheckElementList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 ArrayList<Integer> list = new ArrayList<>();
	        list.add(10);
	        list.add(20);
	        list.add(30);
	        list.add(40);
	         int search=25;
	         if(list.contains(search)) {
	        	 System.out.println("element fount");
	         }else {
	        	 System.out.println("not found");
	        	 
	         }

	}

}
