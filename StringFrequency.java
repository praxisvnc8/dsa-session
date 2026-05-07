// Findind the frequence of character occurence in a string
import java.util.HashMap;

public class StringFrequency {
    public static void main (String args[]){
        String str = "banana";

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < str.length(); i++) {
            // extracting the character
            char ch = str.charAt(i);
            
            // if(map.containsKey(ch)) {
            //     map.put(ch, map.get(ch) + 1);
            // }
            // else {
            //     map.put(ch, 1);
            // }
            // optimized modern code
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        System.out.println(map);
    }
    
}
