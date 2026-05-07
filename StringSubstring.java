// program to list all the possible substring for the given string
public class StringSubstring {
    public static void main(String args[]) {
        String str = "Ackerman";

        for(int i = 0; i < str.length(); i++){
            for(int j = i+1; j< str.length(); j++){
                System.out.println(str.substring(i, j));
            }
        }
    }
}
