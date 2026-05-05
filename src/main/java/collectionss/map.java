package collectionss;

import java.util.HashMap;
import java.util.Map;
import java.util.HashMap;

public class map {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		        // Create Map
		        Map<Integer, String> map = new HashMap<>();

		        // 1️⃣ put() – Add key-value pairs
		        map.put(101, "Sapna");
		        map.put(102, "Amit");
		        map.put(103, "Riya");

		        // 2️⃣ get() – Get value using key
		        System.out.println("Value of key 101: " + map.get(101));

		        // 3️⃣ containsKey()
		        System.out.println("Contains key 102? " + map.containsKey(102));

		        // 4️⃣ containsValue()
		        System.out.println("Contains value 'Riya'? " + map.containsValue("Riya"));

		        // 5️⃣ size()
		        System.out.println("Size: " + map.size());

		        // 6️⃣ keySet() – All keys
		        System.out.println("All Keys: " + map.keySet());

		        // 7️⃣ values() – All values
		        System.out.println("All Values: " + map.values());

		        // 8️⃣ entrySet() – All key-value pairs
		        System.out.println("All Entries: " + map.entrySet());

		        // 9️⃣ remove() – Remove a key
		        map.remove(102);
		        System.out.println("After removing key 102: " + map);

		        // 🔟 replace() – Replace value of a key
		        map.replace(103, "Priya");
		        System.out.println("After replace on key 103: " + map);

		        // 1️⃣1️⃣ isEmpty()
		        System.out.println("Map empty? " + map.isEmpty());

		        // 1️⃣2️⃣ clear() – Remove all data
		        map.clear();
		        System.out.println("After clear(): " + map);
		    }
		}


	
