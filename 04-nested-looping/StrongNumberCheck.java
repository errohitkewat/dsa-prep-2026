import java.util.Scanner;

public class StrongNumberCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int copy = num;
        int sum = 0;

        sc.close();

        while (num > 0) {
            int digit = num % 10;
            int fact = 1;

            for (int i = 1; i <= digit; i++) {
                fact = fact * i;
            }

            sum = sum + fact;
            num = num / 10;
        }

        if(sum == copy){
            System.out.print("Strong number");
        }
        else {
            System.out.print("Not strong number");
        }
    }
}
