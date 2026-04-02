import java.util.Scanner;
public class Task_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char choice;
        do {
            // Displaying the Menu
            System.out.println("\n-------------------------------------------");
            System.out.println("Choose what operation you want to perform:");
            System.out.println("A. Convert from any system to the decimal system");
            System.out.println("B. Convert from decimal system to another system");
            System.out.println("C. Summing up numbers from different systems");
            System.out.println("D. Subtracting numbers from different systems");
            System.out.println("E. Multiplying numbers from different systems");
            System.out.println("F. Dividing numbers from different systems");
            System.out.println("W. Exit the program");
            System.out.print("Your choice: ");
            choice = sc.next().toUpperCase().charAt(0);
            switch (choice) {
                case 'A':
                    System.out.print("Enter the number: ");
                    String numA = sc.next();
                    System.out.print("Enter its base (2, 8, 10, 16, etc.): ");
                    int baseA = sc.nextInt();
                    int decimalA = Integer.parseInt(numA, baseA);
                    System.out.println("Value in decimal: " + decimalA);
                    break;
                case 'B':
                    System.out.print("Enter decimal number: ");
                    int decNumB = sc.nextInt();
                    System.out.print("Enter target base (2, 8, 10, 16, etc.): ");
                    int targetBase = sc.nextInt();
                    System.out.println("Result: " + Integer.toString(decNumB, targetBase).toUpperCase());
                    break;
                case 'C': // Summing
                case 'D': // Subtracting
                case 'E': // Multiplying
                case 'F': // Dividing
                    performMath(choice, sc);
                    break;
                case 'W':
                    System.out.println("Terminating program...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 'W');
    }
    public static void performMath(char op, Scanner sc) {
        try {
            System.out.print("Enter first number: ");
            String n1 = sc.next();
            System.out.print("Enter its base: ");
            int b1 = sc.nextInt();
            System.out.print("Enter second number: ");
            String n2 = sc.next();
            System.out.print("Enter its base: ");
            int b2 = sc.nextInt();
            int val1 = Integer.parseInt(n1, b1);
            int val2 = Integer.parseInt(n2, b2);
            int result = 0;
            if (op == 'C') result = val1 + val2;
            else if (op == 'D') result = val1 - val2;
            else if (op == 'E') result = val1 * val2;
            else if (op == 'F') result = val1 / val2;
            System.out.println("Result (in Decimal): " + result);
            System.out.println("Result (in Hex): " + Integer.toHexString(result).toUpperCase());
            System.out.println("Result (in Binary): " + Integer.toBinaryString(result));
        } catch (Exception e) {
            System.out.println("Error in calculation. Check your bases/numbers.");
        }
    }
}