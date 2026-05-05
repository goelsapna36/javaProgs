package collectionss;

import java.util.Hashtable;
import java.util.Enumeration;
public class hashtales {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Hashtable <Integer,String> ht = new Hashtable<>();
		ht.put(101, "sapna");
		ht.put(102, "sea");
		ht.put(103, "deepak");

		ht.put(104, "sap");
		ht.put(105, "riya");

		
		ht.put(106, "Lenovo");

		ht.put(106, "hp");
		System.out.println(ht);
		System.out.println(ht.remove(103));
		System.out.println(ht.get(106));
		System.out.println(ht.containsKey(105));
		System.out.println(ht.containsValue("riya"));
		System.out.println(ht.size());
		System.out.println(ht.replace(106, "human"));
		System.out.println(ht);


	}

}
