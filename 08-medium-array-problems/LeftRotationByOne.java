import java.util.Arrays;

public class LeftRotationByK {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50 };
        int first = arr[0];
        int k = 2;

        for (int j = 1; j <= k; j++) {
            first = arr[j - 1];
            for (int i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = first;
        }

        System.out.println(Arrays.toString(arr));
    }
}
