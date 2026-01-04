import java.util.Scanner;

public class RectangleStars_Step5 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scan.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scan.nextInt();

        // STEP 2–5: Nested Loops to Print Rectangle
        for (int i = 0; i < rows; i++) {

            for (int j = 0; j < cols; j++) {
                System.out.print("*");
            }

            // STEP 5: Move to the Next Line
            System.out.println();
        }

        scan.close();
    }
}
