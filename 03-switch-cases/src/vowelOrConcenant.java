import java.util.Scanner;

public class vowelOrConcenant {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character to check vowel or consonant: ");
        char  ch = sc.nextLine().charAt(0);

        switch (ch) {
            case 'a', 'e', 'i', 'o', 'u', 'A', 'E', 'I', 'O', 'U' -> {
                System.out.println("Vowel");
            }
            default -> {
                System.out.println("Consonant");
            }
        }
    }
}
