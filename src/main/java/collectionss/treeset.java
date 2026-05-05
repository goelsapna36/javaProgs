package collectionss;

import java.util.Iterator;
import java.util.TreeSet;

public class treeset {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        // 1. Create TreeSet
		        TreeSet<Integer> ts = new TreeSet<>();

		        // 2. add() – add elements (sorted automatically)
		        ts.add(10);
		        ts.add(30);
		        ts.add(20);
		        ts.add(40);
		        ts.add(50);
		        System.out.println("TreeSet: " + ts);

		        // 3. contains() – check if element exists
		        System.out.println("Contains 20? " + ts.contains(20));

		        // 4. size() – number of elements
		        System.out.println("Size: " + ts.size());

		        // 5. isEmpty() – check if empty
		        System.out.println("Is Empty? " + ts.isEmpty());

		        // 6. remove() – remove element
		        ts.remove(30);
		        System.out.println("After remove 30: " + ts);

		        // 7. first() – smallest element
		        System.out.println("First: " + ts.first());

		        // 8. last() – largest element
		        System.out.println("Last: " + ts.last());

		        // 9. higher(e) – next higher than e
		        System.out.println("Higher(20): " + ts.higher(20));

		        // 10. lower(e) – next lower than e
		        System.out.println("Lower(20): " + ts.lower(20));

		        // 11. ceiling(e) – >= e
		        System.out.println("Ceiling(25): " + ts.ceiling(25));

		        // 12. floor(e) – <= e
		        System.out.println("Floor(25): " + ts.floor(25));

		        // 13. pollFirst() – remove & return first
		        System.out.println("PollFirst: " + ts.pollFirst());
		        System.out.println("After PollFirst: " + ts);

		        // 14. pollLast() – remove & return last
		        System.out.println("PollLast: " + ts.pollLast());
		        System.out.println("After PollLast: " + ts);

		        // 15. subSet(from, to) – elements from 'from' (inclusive) to 'to' (exclusive)
		        System.out.println("SubSet 20-50: " + ts.subSet(20, 50));

		        // 16. headSet(to) – elements less than 'to'
		        System.out.println("HeadSet 40: " + ts.headSet(40));

		        // 17. tailSet(from) – elements >= 'from'
		        System.out.println("TailSet 20: " + ts.tailSet(20));

		        // 18. iterator() – traverse in ascending order
		        System.out.print("Iterator: ");
		        Iterator<Integer> it = ts.iterator();
		        while (it.hasNext()) {
		            System.out.print(it.next() + " ");
		        }
		        System.out.println();

		        // 19. descendingIterator() – traverse in descending order
		        System.out.print("Descending Iterator: ");
		        Iterator<Integer> dit = ts.descendingIterator();
		        while (dit.hasNext()) {
		            System.out.print(dit.next() + " ");
		        }
		        System.out.println();

		        // 20. clear() – remove all elements
		        ts.clear();
		        System.out.println("After clear: " + ts);
		    }
		}


	
