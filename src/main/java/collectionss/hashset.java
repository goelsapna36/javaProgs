package collectionss;

import java.util.*;

public class hashset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	

	

		        // 1. Create HashSet
		        HashSet<String> set = new HashSet<>();

		        // 2. add()
		        set.add("Apple");
		        set.add("Mango");
		        set.add("Banana");
		        set.add("Apple"); // duplicate - ignore

		        // 3. addAll()
		        HashSet<String> set2 = new HashSet<>();
		        set2.add("Orange");
		        set2.add("Grapes");
		        set.addAll(set2);

		        // 4. contains()
		        System.out.println("Contains Mango? " + set.contains("Mango"));

		        // 5. containsAll()
		        System.out.println("Contains All set2? " + set.containsAll(set2));

		        // 6. size()
		        System.out.println("Size: " + set.size());

		        // 7. isEmpty()
		        System.out.println("Is Empty? " + set.isEmpty());

		        // 8. remove()
		        set.remove("Banana");

		        // 9. removeAll()
		        set.removeAll(set2); // remove orange+grapes

		        // 10. retainAll()
		        HashSet<String> keep = new HashSet<>();
		        keep.add("Apple");
		        set.retainAll(keep);  // set me sirf Apple rakhega

		        // 11. iterator()
		        Iterator<String> it = set.iterator();
		        while (it.hasNext()) {
		            System.out.println("Iterator: " + it.next());
		        }

		        // 12. toArray()
		        Object arr[] = set.toArray();
		        System.out.println("Array length: " + arr.length);

		        // 13. clone()
		        HashSet<String> clonedSet = (HashSet<String>) set.clone();
		        System.out.println("Cloned Set: " + clonedSet);

		        // 14. clear()
		        set.clear();
		        System.out.println("After clear: " + set);
		    }
		}


	
