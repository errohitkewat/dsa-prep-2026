import java.util.Arrays;

public class MultiplicationOfPreviousAndNext {
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 4, 5 };
        int original[] = arr.clone();


        for (int i = 0; i < arr.length ; i++) {
            if (i == 0) {
                arr[i] = original[i] * original[i + 1];
            }
            else if (i == arr.length - 1) {
                arr[i] = original[i] * original[i - 1];
            }
            else {
                arr[i] = original[i - 1] * original[i + 1]; 
            }
        }

        System.out.println(Arrays.toString(arr));
    }
}

