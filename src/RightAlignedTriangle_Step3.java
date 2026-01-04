import java.util.Scanner;

public class RightAlignedTriangle_Step3 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scan.nextInt();

        // STEP 2: Outer Loop
        for (int row = 1; row <= n; row++) {

            // STEP 3: Space Loop (alignment)
            for (int space = 1; space <= n - row; space++) {
                System.out.print("_ "); // underscore shows spaces clearly
            }

            System.out.println();
        }

        scan.close();
    }
}
