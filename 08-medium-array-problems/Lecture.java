import java.util.Arrays;
import java.util.Scanner;

public class Lecture {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int arr[] = { 10, 20, 30, 40, 50 };
        int temp[] = new int[arr.length];
        int shallowCopyOfArr[] = arr;

        for (int i = 0; i < arr.length; i++) {
            temp[i] = arr[i];
        }

        temp[0] = 100;
        shallowCopyOfArr[2] = 555;

        System.out.println("Temp = " + Arrays.toString(temp));
        System.out.println("Arr = " + Arrays.toString(arr));
        System.out.println("ShallowCopyOfArr = " + Arrays.toString(shallowCopyOfArr));
    }
}
