

public class GreatestElementOfArray {
    public static void main(String[] args) {
        int[] arr = new int[] { 36, 74, 43, 45, 12, 78 };
        int max = arr[0];
        int idx = 0;

        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
                idx = i;
            }
        }

        System.out.println("Greatest element is " + max + " and its index is " + idx);
    }
}
