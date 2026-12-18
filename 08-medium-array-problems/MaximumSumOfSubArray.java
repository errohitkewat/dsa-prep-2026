public class MaximumSumOfSubArray {
    public static void main(String[] args) {
        int arr[] = { 1000, -1000, 2000, -500, 500, 100 };
        int maxSum = 0;
        
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;

            for (int j = i; j < arr.length; j++) {
                sum = sum + arr[j];
            }

            if (sum > maxSum) {
                maxSum = sum;
            }
        }

        System.out.println(maxSum);
    }
}
