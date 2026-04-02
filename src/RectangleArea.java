import java.util.Scanner;

public class RectangleArea {
    // Fields (Variables) to store data
    private double sideA;
    private double sideB;
    private double area;

    public void getData() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the length of side A: ");
        sideA = scanner.nextDouble();
        System.out.print("Enter the length of side B: ");
        sideB = scanner.nextDouble();
    }

    // b) Method to perform the computation
    public void computeField() {
        area = sideA * sideB;
    }

    // c) Method to display info and result
    public void fieldDisplay() {
        System.out.println("\n--- Rectangle Details ---");
        System.out.printf("Side A: %.2f\n", sideA);
        System.out.printf("Side B: %.2f\n", sideB);
        System.out.printf("The calculated area is: %.2f\n", area);
    }
}
