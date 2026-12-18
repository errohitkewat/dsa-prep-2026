import java.util.Arrays;

public class TwoSum {
    public static void main(String[] args) {
        int nums[] = { 1, 3, 5, 2, 11, 15, 7 };
        int target = 9;
        int indices[] = new int[2];

        outer:
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;

            for (int j = i + 1; j < nums.length; j++) {
                sum = nums[i] + nums[j];

                if (sum == target) {
                    indices[0] = i;
                    indices[1] = j;
                    break outer;
                }
            }
        }

        System.out.println(Arrays.toString(indices));
    }
}
