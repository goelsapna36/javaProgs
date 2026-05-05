package testPakage;

public class MxiCharRepe {

    public static void main(String[] args) {

        String s = "abbssscc";
        int arr[] = new int[127];

        // Count frequency
        for(int i = 0; i < s.length(); i++) {
            arr[s.charAt(i)]++;  
        }

        int max = -1;
        char c = ' ';

        // Find max repeating
        for(int i = 0; i < s.length(); i++) {

            if(max < arr[s.charAt(i)]) {
                max = arr[s.charAt(i)];
                c = s.charAt(i);
            }
        }

        System.out.println("Max repeating char: " + c);
    }
}
