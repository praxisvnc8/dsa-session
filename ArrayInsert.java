public class ArrayInsert {
    public static void main(String args[]) {
        int[] arr = new int[6];

        arr[0] = 10;
        arr[1] = 20;
        arr[2] = 30;
        arr[3] = 40;

        int size = 4;
        int pos = 2;
        int value = 25;

        for(int i = size; i > pos; i--){
            arr[i] = arr[i-1];
        }
        arr[pos] = value;
        for(int i = 0; i < arr.length; i++){
            System.out.println(arr[i]);
        }
    }
}
