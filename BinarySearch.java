// Need to fix the while loop infinite execution
public class BinarySearch {
    public static void main(String args[]){
        int [] arr = {10, 20, 30, 40, 50, 60};

        int target= 40;
        int low = 0;
        int high = arr.length - 1;
        boolean found = false;

        while (low <= high){
            int mid = (low+high)/2;

            if(arr[mid] == target) {
                found = true;
                System.out.println("Element found at index:" +mid);
                break;
            }
            else if(arr[mid]<target){
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

    }
}
