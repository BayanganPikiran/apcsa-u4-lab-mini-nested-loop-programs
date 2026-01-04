import java.util.Scanner;

public class RightAlignedTriangle_Step5 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scan.nextInt();

        // STEP 2–5: Nested Loops with Alignment and Numbers
        for (int row = 1; row <= n; row++) {

            // STEP 3: Print leading spaces
            for (int space = 1; space <= n - row; space++) {
                System.out.print("  "); // two spaces for alignment
            }

            // STEP 4: Print numbers
            for (int num = 1; num <= row; num++) {
                System.out.print(num + " ");
            }

            // STEP 5: Move to the next line
            System.out.println();
        }

        scan.close();
    }
}

