package interfaces;

import java.util.Stack;

public class STACK {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Stack<Integer> stack = new Stack<>();
//		stack.push(10);
//		stack.push(20);
//		System.out.println(stack.pop());
//		System.out.println(stack.peek());
//		System.out.println(stack);
//		System.out.println(stack.search(10));
//		System.out.println(stack.isEmpty());
//		
//		String s = "sapna";
//		Stack<Character> st = new Stack<>();
//
//		// Push each character into the stack
//		for(char c : s.toCharArray()) 
//		    st.push(c);
//
//		// Pop and print until the string is empty
//		while(!s.isEmpty()) 
//		    System.out.println(st.pop());
		
		int n = 10;
		Stack<Integer> st1 = new Stack<>();

		while(n > 0) {
		    st1.push(n % 2);
		    n /= 2;
		}
		while(!st1.isEmpty()) System.out.print(st1.pop());


		

		





	}

}
