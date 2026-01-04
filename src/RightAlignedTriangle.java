import java.util.Scanner;

public class RightAlignedTriangle {

    public static void main(String[] args) {

        // =========================
        // STEP 1: Collect and Store Input
        // =========================
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scan.nextInt();

        // =========================
        // STEP 2: Set Up the Outer Loop (Rows)
        // =========================
        for (int row = 1; row <= n; row++) {

            // =========================
            // STEP 3: Add the Space Loop
            // =========================
            // Print leading spaces to right-align the row
            for (int space = 1; space <= n - row; space++) {
                System.out.print("  ");   // two spaces for alignment
            }

            // =========================
            // STEP 4: Add the Number Loop
            // =========================
            // Print numbers from 1 up to the current row
            for (int num = 1; num <= row; num++) {
                System.out.print(num + " ");
            }

            // =========================
            // STEP 5: Move to the Next Line
            // =========================
            System.out.println();
        }

        scan.close();
    }
}
