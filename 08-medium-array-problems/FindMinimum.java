

public class FindMinimum {
    public static void main(String[] args) {
        int A[] = { 8,6,4,5,7,9,2 };
        char B[] = { 'c', 'a', 'b', 'b', 'a', 'c', 'a' };

        if (A.length < 3) {
            System.out.println(Math.min(A[0], A[1]));
        }
        else {
            int sumOfA = 0;
            int sumOfB = 0;
            int sumOfC = 0;

            for (int i = 0; i < A.length; i++) {
                if (B[i] == 'a') {
                    sumOfA += A[i];
                } else if (B[i] == 'b') {
                    sumOfB += A[i];
                } else if (B[i] == 'c') {
                    sumOfC += A[i];
                }
            }
            
            System.out.println(Math.min((sumOfA + sumOfB), sumOfC));
        }
    }
}
