import java.util.Scanner;

public class WhileLoopLecture {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        // int num = 1;

        // while (num <= 10) {
        //     System.out.println(num);
        //     num++;
        // }


        // Write a program to calculate the total of digits of a number.
        // System.out.println("Enter a number: ");
        // int num = sc.nextInt();

        // int sum = 0;

        // while (num > 0) {
        //     int digit = num % 10;
        //     sum = sum + digit;
        //     num = num / 10;
        // }

        // System.out.println(sum);




        // Write a program to reverse a number.
        // System.out.print("Enter a number: ");
        // int num = sc.nextInt();

        // int rev = 0;

        // while (num > 0) {
        //     int digit = num % 10;
        //     rev = (rev * 10) + digit;
        //     num = num / 10;
        // }

        // System.out.println("Reversed number is: " + rev);




        // Write a program to check a number is palindrome or not 
        // System.out.print("Enter a number: ");
        // int num = sc.nextInt();
        // int copy = num;

        // int rev = 0;

        // while (copy > 0) {
        //     int digit = copy % 10;
        //     rev = (rev * 10) + digit;
        //     copy = copy / 10;
        // }

        // System.out.println(num == rev ? "Palindrome" : "Not Palindrome");




        // Write a program to check a number is automorphic or not 
        // System.out.print("Enter a number : ");
        // int num = sc.nextInt();
        // int copy = num;
        // int count = 0;

        // int sqr = num * num;

        // while (copy > 0) {
        //     count++;
        //     copy = copy / 10;
        // }

        // System.out.println(num == sqr % Math.pow(10, count) ? "Automorphic" : "Not Automorphic");






        sc.close();
    }
}
