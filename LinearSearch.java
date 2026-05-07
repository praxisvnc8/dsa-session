public class LinearSearch {
    public static void main (String args[]) {
        int[] arr = {5, 15, 30, 45, 60};

        int target = 45;
        boolean found = false;

        for(int i = 0; i < arr.length; i++) {
            if (arr[i] == target){
                found = true;
                System.out.println("Element found at index:" +i);
                break;
            }

        }

      if(!found) {
        System.out.println("Element not found.");
    }
}
}
