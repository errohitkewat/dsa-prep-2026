
public class SecondGreatestElement {
    public static void main(String[] args) {
        int[] arr = new int[] { 12, 34, 65, 23, 56, 87, 87, 23, 45 };

        int greatest = Math.max(arr[0], arr[1]);
        int secondGreatest = Math.min(arr[0], arr[1]);

        for (int i = 2; i < arr.length; i++) {
            if (arr[i] > greatest) {
                secondGreatest = greatest;
                greatest = arr[i];
            }
            else if (arr[i] > secondGreatest && arr[i] != greatest) {
                secondGreatest = arr[i];
            }
        }

        System.out.println("Greatest is " + greatest + " and second greatest is " + secondGreatest) ;
    }
}
