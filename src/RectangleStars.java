import java.util.Scanner;

public class RectangleStars {

    public static void main(String[] args) {

        // =========================
        // STEP 1: Collect and Store Input
        // =========================
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scan.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scan.nextInt();

        // =========================
        // STEP 2: Set Up the Outer Loop (Rows)
        // =========================
        for (int i = 0; i < rows; i++) {

            // =========================
            // STEP 3: Add the Inner Loop (Columns)
            // =========================
            for (int j = 0; j < cols; j++) {

                // =========================
                // STEP 4: Print the Stars
                // =========================
                System.out.print("*");
            }

            // =========================
            // STEP 5: Move to the Next Line
            // =========================
            System.out.println();
        }

        scan.close();
    }
}
