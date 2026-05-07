public class ArrayDelete {
    public static void main (String args[]) {
        int [] arr = {10, 20, 30, 40, 50};
        int pos = 2;
        int size = arr.length;

        for(int i = pos; i < size -1; i++) {
            arr[i] = arr[i + 1];
        }
        size --;

        for(int i = 0; i < arr.length; i ++) {
            System.out.println(arr[i]);
        }
    }
}
