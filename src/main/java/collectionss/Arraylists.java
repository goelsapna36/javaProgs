package collectionss;

import java.util.ArrayList;
import java.util.Arrays;

public class Arraylists {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList al = new ArrayList();
		al.add("sap");
		al.add(0,12);
		al.add(null);
		al.add(23);
		al.add("sapna");
		al.add(34);
		
		al.set(4, "om");
		System.out.println(al);
		 System.out.println( al.size());
		 System.out.println( al.get(3));
		 System.out.println(al.indexOf(1));
		 System.out.println(al.get(3));
		
//		System.out.println(al);
		//create seocund arrylist and pass the first list menas all list presnet in second
//		ArrayList al1 = new ArrayList(al);
//		System.out.println(al1);
		//second array we use all method list add in secoud one
//		ArrayList al2 = new ArrayList();
//		al2.add("Sapna singh");
		//al.addAll(al2);
//		System.out.println(al);
//		al.remove(0);
//		System.out.println(al);
		
//		
//		
//		ArrayList<String> list1 = new ArrayList<>(Arrays.asList("A","B","C","D"));
//        ArrayList<String> list2 = new ArrayList<>(Arrays.asList("B","D"));
//
//        list1.removeAll(list2);  // removes B and D from list1
//
//        System.out.println(list1);  // Output: [A, C]
//        ArrayList al1 = new ArrayList();
//        al.add(34);
//        al.add(0,12);
//        al.add(null);
//        al.add("sh");
//        al.add("sapna");
//        al.add(34);
//
//        System.out.println("Original al: " + al);
//
//        // Create another ArrayList with elements to remove
//        ArrayList a = new ArrayList();
//        a.add(23);
//        a.add("s");
//        a.add("riya");
//
//        // Remove all elements from al that are present in a
//        al1.removeAll(a);
//
//        System.out.println("After removeAll: " + al1);
    
        //System.out.println( al.size());
       System.out.println(al.getLast());
        //System.out.println( al.clone());

	}

}
