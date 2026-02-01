import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = readInt(sc, "Enter the first number: ");
        int b = readInt(sc, "Enter the second number: ");

        int sum = a + b;
        System.out.println("Sum: " + sum);

        sc.close();
    }

    // Helper method for safe integer input
    private static int readInt(Scanner sc, String message) {
        System.out.print(message);

        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid number.");
            sc.next(); // discard invalid input
            System.out.print(message);
        }

        return sc.nextInt();
    }
}
