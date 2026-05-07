// Program to write the reverse of a string
public class StringReverse {
    public static void main(String args[]){
        String str = "Ackerman";

    //     String rev = "";


    //     for(int i = str.length() -1 ; i >= 0; i --){
    //         rev += str.charAt(i);
    //     }

    //     System.out.println(rev);
    // }


        ReverseString(str);
    }
    
    private static void ReverseString(String str){
        char[] arr = str.toCharArray();
        int start = 0;
        int end = arr.length -1;
        for(int i = 0; i < arr.length / 2; i++){
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start ++;
            end --;
        }
        System.out.println(new String(arr));
    }
}
