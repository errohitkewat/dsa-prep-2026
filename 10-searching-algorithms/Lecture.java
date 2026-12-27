public class Lecture {

    // Linear search algorithm 
    static int linearSearch(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target)
                return i;
        }

        return -1;
    }


    // Binary search algorithm
    static int binarySearch(int arr[], int target) {
        int first = 0;
        int last = arr.length - 1;
        
        while (first <= last) {
            int mid = first + (last - first) / 2;

            if (target == arr[mid]) {
                return mid;
            } else if (target < arr[mid]) {
                last = mid - 1;
            } else
                first = mid + 1;
        }
        
        return -1;
    }


    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80 };
        int target = 40;


        // Linear search 
        /* int index = linearSearch(arr, target);
        if (index == -1)
            System.out.println("Target not found!");
        else
            System.out.println("Target found at index " + index); */
        



        // Binary Search
        int targetIndex = binarySearch(arr, target);

        if (targetIndex == -1) System.out.println("Target not found");
        else System.out.println("Target found on index " + targetIndex);
    }
}
