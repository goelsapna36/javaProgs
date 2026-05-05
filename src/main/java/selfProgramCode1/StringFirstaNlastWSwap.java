package selfProgramCode1;

public class StringFirstaNlastWSwap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "My name is sapna";
		String[] wards = str.split(" ");

		for (int i = 0; i < wards.length; i++) {
			System.out.println(wards[i] + " ");

		}
		System.out.println("after swap");
		String rev= wards[0];
		wards[0]=wards[3];
		wards[3]=rev;
		System.out.println(String.join(" ", wards));
		

	}

}
