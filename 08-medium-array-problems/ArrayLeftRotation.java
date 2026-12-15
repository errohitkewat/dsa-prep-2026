import java.util.Arrays;

public class ArrayLeftRotation {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50 };
        int firstElem = arr[0];

        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        arr[arr.length - 1] = firstElem;

        System.out.println(Arrays.toString(arr));
    }
}
