package rahulshettycodes;

import java.util.Stack;

public class ReverseNumberEasy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int number = 1234;
		Stack<Integer> s = new Stack<>();

		while (number > 0) {
		    s.push(number % 10);  // Push last digit
		    number = number / 10; // Remove last digit
		}

		System.out.print("Reversed Number: ");
		while(!s.isEmpty()) {
		    System.out.print(s.pop());
		}
	}
}