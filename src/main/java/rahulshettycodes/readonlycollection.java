package rahulshettycodes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class readonlycollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList list = new ArrayList();
		list.add(34);
		list.add(21);
		list.add(32);
		list.add(42);
		System.out.println(list);
		List<Integer> readonly = Collections.unmodifiableList(list);
	
		System.out.println(readonly);
		//readonly.add(32);

	}

}
