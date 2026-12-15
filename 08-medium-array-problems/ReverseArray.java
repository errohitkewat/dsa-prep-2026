import java.util.Arrays;

public class ReverseArray {
    public static void main(String[] args) {
        int arr[] = { 10, 20, 30, 40, 50 };
        int reverse[] = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            reverse[i] = arr[arr.length - 1 - i];
        }

        System.out.println(Arrays.toString(reverse));
    }
}
