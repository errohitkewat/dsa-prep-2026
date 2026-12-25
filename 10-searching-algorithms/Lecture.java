public class Lecture {

    static int linearSearch(int arr[], int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target)
                return i;
        }

        return -1;
    }

    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50, 60, 70, 80 };
        int target = 60;

        int index = linearSearch(arr, target);

        if (arr[index] == target)
            System.out.println("Found at index " + index);
        else
            System.out.println("Target not found!");
    }
}
