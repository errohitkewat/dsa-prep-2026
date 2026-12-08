import java.util.Scanner;

public class DoWhileLoopLecture {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        
        // int num;

        // do{
        //     System.out.println("Hello!");

        //     System.out.print("Enter 1 for printing hello, otherwise enter anything terminate: ");
        //     num = sc.nextInt();
        
        // } while (num == 1);





        // write a menu driven calculator program 
        int n, num1, num2;

        do{
            System.out.println("Enter 1 for sum\n" + 
                "Enter 2 for Subtraction\n" + 
                "Enter 3 for multiplication\n" + 
                "Enter 4 for division\n"
            );
            n = sc.nextInt();

            System.out.println("\n");

            System.out.print("Enter first number: ");
            num1 = sc.nextInt();

            System.out.print("Enter second number: ");
            num2 = sc.nextInt();

            if(n == 1){
                System.out.println("Your sum is: " + (num1 + num2));
                System.out.println("\n");
            }
            else if(n == 2) {
                System.out.println("Your subtraction is: " + (num1 - num2));
                System.out.println("\n");
            }
            else if(n == 3) {
                System.out.println("Your Multiplication is: " + (num1 * num2));
                System.out.println("\n");
            }
            else if (n == 4) {
                System.out.println("Your Division is: " + (num1 / num2));
                System.out.println("\n");
            }
            else {
                System.out.println("Please enter a number from 1 to 6!");
                System.out.println("\n");
            }


            System.out.print("Enter 5 to continue: ");
            n = sc.nextInt();
            System.out.println("\n");

        } while(n == 5);
    }
}
