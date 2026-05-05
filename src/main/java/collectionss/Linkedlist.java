package collectionss;

import java.util.LinkedList;

public class Linkedlist {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LinkedList<String> list = new LinkedList<>();
		LinkedList<String> list2 = new LinkedList<>();
		LinkedList<Double> list3 = new LinkedList<>();
		
		System.out.println(list);
		
		list2.add("sapna");
		list2.addFirst("singh");
		list2.addLast("sap");
		list2.addAll(list);
		System.out.println(list2);

        // Adding elements
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Banana"); // duplicate allowed

        System.out.println(list);

        System.out.println("-------------------------");

        
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Banana");

        System.out.println(list);

        System.out.println("First: " + list.getFirst());
        System.out.println("Last: " + list.getLast());

        list.set(1, "Orange");
        list.remove("Apple");

        list.addFirst("Grapes");
        list.addLast("Pineapple");

        System.out.println(list);

        for(String fruit : list){
            System.out.println(fruit);
        }
	}
	

}
