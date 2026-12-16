import java.util.Arrays;
import java.util.Scanner;

public class LeftRotationByK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = { 10, 20, 30, 40, 50 };
        int count = 0;

        int k = sc.nextInt();
        k = k % arr.length;

        sc.close();

        for (int j = 1; j <= k; j++) {
            count++;
            int first = arr[0];
            for (int i = 0; i < arr.length - 1; i++) {
                arr[i] = arr[i + 1];
            }
            arr[arr.length - 1] = first;
        }

        System.out.println(count);
        System.out.println(Arrays.toString(arr));
    }
}
