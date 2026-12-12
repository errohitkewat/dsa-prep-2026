import java.util.Scanner;

public class calculateArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String shape = sc.nextLine();

        sc.close();

        switch (shape) {
            case "circle" -> {
                double radius = sc.nextDouble();
                System.out.print(Math.PI * radius * radius);
            }

            case "rectangle" -> {
                double height = sc.nextDouble();
                double width = sc.nextDouble();

                System.out.print(height * width);
            }

            case "triangle" -> {
                double base = sc.nextDouble();
                double height = sc.nextDouble();

                System.out.print((base * height) / 2.0);
            }

            default -> System.out.println("Invalid shape");
        }
    }
}
