package interfaces;

import java.util.Collections;
import java.util.Vector;

public class vactor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Vector<Integer> v = new Vector<>();
		v.add(10);
		v.add(20);
		v.add(0, 90);
		v.remove(0);
		Collections.sort(v);

		System.out.println(v.contains(20));

		System.out.println(v.capacity());


	}

}
