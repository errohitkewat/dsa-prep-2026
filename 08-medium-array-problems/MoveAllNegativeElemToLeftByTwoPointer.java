import java.util.Arrays;

public class MoveAllNegativeElemToLeftByTwoPointer {
    public static void main(String[] args) {
        int arr[] = { 10, -20, -22, 32, 45, -56, 78, -34 };

        int j = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
                j++;
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}
