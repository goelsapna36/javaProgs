package collectionss;

import java.util.HashMap;
import java.util.Map;

public class hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		        Map<Integer, String> map = new HashMap<>();

		        // Add data
		        map.put(101, "Sapna");
		        map.put(102, "Amit");
		        map.put(103, "Riya");

		        // Get value
		        System.out.println("Value of key 102: " + map.get(102));

		        // Check key and value
		        System.out.println("Contains key 101? " + map.containsKey(101));
		        System.out.println("Contains value 'Riya'? " + map.containsValue("Riya"));

		        // Remove a key
		        map.remove(103);

		        // Replace value
		        map.replace(102, "Aman");

		        // Size
		        System.out.println("Size: " + map.size());

		        // Print all keys and values
		        for (Map.Entry<Integer, String> entry : map.entrySet()) {
		            System.out.println(entry.getKey() + " = " + entry.getValue());
		        }
		    }
		}


