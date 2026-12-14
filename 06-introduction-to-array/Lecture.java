import java.util.Arrays;
import java.util.Scanner;

public class Lecture {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // System.out.print("Give the size of array: ");
        // int size = sc.nextInt();

        // int[] arr = new int[size];

        // System.out.println("Now give the values of array one by one");
        // for (int i = 0; i < size; i++) {
        //     arr[i] = sc.nextInt();
        // }

        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }

        int[] arr = new int[] { 10, 20, 30, 40, 50 };

        // for (int i = 0; i < arr.length; i++) {
        //     System.out.println(arr[i]);
        // }


        // for (int temp : arr) {
        //     System.out.print(temp + " ");
        // }


        System.out.println(Arrays.toString(arr));

        sc.close();
    }
}
