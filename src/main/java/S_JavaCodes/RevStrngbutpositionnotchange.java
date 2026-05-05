package S_JavaCodes;

public class RevStrngbutpositionnotchange {

    public static void main(String[] args) {

        String s = "test output";
        String[] word = s.split(" ");
        String rev = "";

        for (String words : word) {
            String reverseword = "";
            
            for (int i = words.length() - 1; i >= 0; i--) {
                reverseword = reverseword + words.charAt(i);
            }

            rev = rev + reverseword + " ";
        }

        System.out.println(rev.trim());
    }
}
