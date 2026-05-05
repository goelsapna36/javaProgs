package collectionss;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class listItretordemo {

    public static void main(String[] args) {

        List l = new ArrayList();
        l.add(34);
        l.add("sapna");
        l.add(33);
        l.add("singh");
        
        l.remove(1);

        System.out.println(l);

        ListIterator li = l.listIterator();

        while(li.hasNext()) {
            System.out.println(li.next());
        }

        // Remove value 33
    

        System.out.println("===================================");

        while(li.hasPrevious()) {
            System.out.println(li.previous());
        }
        li.set(344);
        System.out.println(l);

    }
}
