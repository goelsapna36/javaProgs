package collectionss;

import java.util.TreeMap;

public class Treemap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		        TreeMap<Integer, String> map = new TreeMap<>();

		        // 1. put()
		        map.put(30, "HP");
		        map.put(10, "Dell");
		        map.put(20, "Lenovo");

		        // TreeMap is automatically sorted by key
		        System.out.println("TreeMap: " + map);

		        // 2. get()
		        System.out.println("Get key 20: " + map.get(20));

		        // 3. remove()
		        map.remove(10);
		        System.out.println("After removing key 10: " + map);

		        // 4. containsKey()
		        System.out.println("Contains key 30? " + map.containsKey(30));

		        // 5. containsValue()
		        System.out.println("Contains value 'HP'? " + map.containsValue("HP"));

		        // 6. size()
		        System.out.println("Size: " + map.size());

		        // 7. isEmpty()
		        System.out.println("Is empty? " + map.isEmpty());

		        // 8. keySet()
		        System.out.println("All Keys: " + map.keySet());

		        // 9. values()
		        System.out.println("All Values: " + map.values());

		        // 10. entrySet()
		        System.out.println("Entries: " + map.entrySet());

		        // 11. firstKey()
		        System.out.println("First Key: " + map.firstKey());

		        // 12. lastKey()
		        System.out.println("Last Key: " + map.lastKey());

		        // 13. higherKey()
		        System.out.println("Higher Key than 20: " + map.higherKey(20));

		        // 14. lowerKey()
		        System.out.println("Lower Key than 20: " + map.lowerKey(20));

		        // 15. clear()
		        map.clear();
		        System.out.println("After clear(): " + map);
		    }
		}



