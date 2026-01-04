import java.util.Scanner;

public class RightAlignedTriangle_Step4 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scan.nextInt();

        // STEP 2: Outer Loop
        for (int row = 1; row <= n; row++) {

            // STEP 3: Space Loop
            for (int space = 1; space <= n - row; space++) {
                System.out.print("_ ");
            }

            // STEP 4: Number Loop
            for (int num = 1; num <= row; num++) {
                System.out.print(num + " ");
            }

            System.out.println();
        }

        scan.close();
    }
}
