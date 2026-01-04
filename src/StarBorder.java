import java.util.Scanner;

public class StarBorder {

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
        // STEP 2–5: Nested Loops with Border Logic
        // =========================
        for (int i = 0; i < rows; i++) {          // outer loop → rows
            for (int j = 0; j < cols; j++) {      // inner loop → columns

                // STEP 4: Apply the Border Condition
                if (i == 0 || i == rows - 1 || j == 0 || j == cols - 1) {
                    System.out.print("*");        // border position
                } else {
                    System.out.print(" ");        // interior position
                }
            }

            // STEP 5: Move to the Next Line
            System.out.println();
        }

        scan.close();
    }
}
