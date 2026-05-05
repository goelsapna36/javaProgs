package collectionss;

import java.util.Stack;

public class stack {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		        Stack<String> stack = new Stack<>();

		        stack.push("Apple");
		        stack.push("Banana");
		        stack.push("Cherry");

		        System.out.println("Stack: " + stack);        // [Apple, Banana, Cherry]
		        System.out.println("Top element: " + stack.peek());  // Cherry
		        System.out.println("Removed: " + stack.pop());       // Cherry
		        System.out.println("Is empty? " + stack.isEmpty());  // false
		        System.out.println("Position of Apple: " + stack.search("Apple")); // 2
		        System.out.println("Stack size: " + stack.size());  // 2
		    }
		}


	


