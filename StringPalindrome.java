// Program to check whether the string is palindrome or not
public class StringPalindrome {
    public static void main (String args[]) {
        String str = "racecar";

        int start = 0;
        int end = str.length() - 1;
        boolean isPalindrome = true;

        while (start <= end) {
            if (str.charAt(start) != str.charAt(end)) {
                isPalindrome = false;
                break;
            }
            start ++;
            end --;
        }
        if(isPalindrome){
            System.out.println("The String is palindrome.");
        } else {
            System.out.println("The string is not palindrome");
        }
    }
    
}
