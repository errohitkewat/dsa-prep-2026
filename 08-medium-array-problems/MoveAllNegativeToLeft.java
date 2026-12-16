import java.util.Arrays;

public class MoveAllNegativeToLeft {
    public static void main(String[] args) {
        int arr[] = { 10, -20, -22, 32, 45, -56, 78, -34 };
        int negativeCount = 0;
        int positiveCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                negativeCount++;
            } else {
                positiveCount++;
            }
        }

        int negativeArray[] = new int[negativeCount];
        int positiveArray[] = new int[positiveCount];

        int n = 0;
        int p = 0;


        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                negativeArray[n] = arr[i];
                n++;
            } else {
                positiveArray[p] = arr[i];
                p++;
            }
        }

        n = 0;
        p = 0;
        for (int i = 0; i < arr.length; i++) {
            if (n < negativeArray.length) {
                arr[i] = negativeArray[n];
                n++;
            } else {
                arr[i] = positiveArray[p];
                p++;
            }
        }


        System.out.println(Arrays.toString(arr));
    }
}
