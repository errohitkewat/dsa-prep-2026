public class SumOfAbsoluteDifferences {
    public static void main(String[] args) {
        int arr[] = { 1,2,3,4,5};
        int sum = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i; j < arr.length; j++) {
                sum = sum + Math.abs(arr[i] - arr[j]);
            }
        }

        System.out.println(sum);
    }
}

