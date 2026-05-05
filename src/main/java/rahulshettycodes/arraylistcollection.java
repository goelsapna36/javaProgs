package rahulshettycodes;

import java.util.ArrayList;
import java.util.Collections;

public class arraylistcollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        Collections.reverse(list);
        System.out.println(list);

	}

}
