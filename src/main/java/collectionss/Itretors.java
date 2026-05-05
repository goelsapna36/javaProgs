package collectionss;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Itretors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	List l=new ArrayList();
	l.add(34);
	l.add("sapna");
	l.add(33);
	Iterator itr =l.iterator();
	while(itr.hasNext()) {
	System.out.println(itr.next());

	}

	}
}
