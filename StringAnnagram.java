// Program to check whether the strings are annagram.
// import java.util.Arrays;
import java.util.HashMap;

public class StringAnnagram {
    public static void main (String args []) {
        String str1 = "silent";
        String str2 = "listen";

        // char[] arr1 = str1.toCharArray();
        // char[] arr2 = str2.toCharArray();

        // Arrays.sort(arr1);
        // Arrays.sort(arr2);

        // if(Arrays.equals(arr2, arr2)) {
        //     System.out.println("The two strings are annagram.");
        // }
        // else {
        //     System.out.println("Not annagram.");
        // }

        // HashMap method

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();
        
        // for(int i = 0; i < str1.length(); i++) {
        //     // extracting the character
        //     char ch = str1.charAt(i);
            
        //     // if(map.containsKey(ch)) {
        //     //     map.put(ch, map.get(ch) + 1);
        //     // }
        //     // else {
        //     //     map.put(ch, 1);
        //     // }
        //     // optimized modern code
        //     map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        // }
        //     for(int i = 0; i < str2.length(); i++) {
        //     // extracting the character
        //     char ch = str2.charAt(i);
            
        //     // if(map.containsKey(ch)) {
        //     //     map.put(ch, map.get(ch) + 1);
        //     // }
        //     // else {
        //     //     map.put(ch, 1);
        //     // }
        //     // optimized modern code
        //     map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        // }
                fillmap(str1, map1);
                fillmap(str2, map2);
    if(map1.equals(map2)) {
        System.out.println("The strings are anagrams!");
    }
    else {
        System.out.println("The strings are not annagrams.");
    }
} 
// More advanced and modern approach
    private static void fillmap(String str, HashMap<Character, Integer> map) {
        for(char ch: str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0)+1);
        }  
        System.out.println(map+"\n");
    }
}
