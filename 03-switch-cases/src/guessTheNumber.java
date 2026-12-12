import java.util.Scanner;

public class guessTheNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int comp = (int)((Math.random() * 100) + 1);
        int user = 0;
        int attempts = 5;

        sc.close();

        while(comp != user) {
            attempts--;

            System.out.print("Guess the number between 1 - 100: ");
            user = sc.nextInt();

            if (user > comp) {
                System.out.println("Too large! 💔");
            }
            else if (user < comp) {
                System.out.println("Too small! 😭");
            }
            else {
                System.out.print("Congrats You guessed the right number 🥳");
                break;
            }

            if(attempts == 0){
                System.out.println("You reached your attempts limit!");
                break;
            }

            System.out.println("Attempts left out: " + attempts);
        }
    }
}
