// Program to count vowels in a string
public class StringCountVowels {
    public static void main (String args[]){
        String str = "Eifel Tower";

        int count = 0;

        str.toLowerCase();

        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);

            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count ++;
            }
        }
        System.out.println("Total number of vowels in a string : " +count);

        }
    }

