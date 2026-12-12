import java.util.Scanner;

public class vowelOrConcenant {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character to check vowel or consonant: ");
        char ch = sc.nextLine().charAt(0);
        
        sc.close();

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
