import java.util.Scanner;

public class RightAlignedTriangle_Step2 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scan.nextInt();

        // STEP 2: Set Up the Outer Loop (Rows)
        for (int row = 1; row <= n; row++) {
            System.out.println("Row " + row);
        }

        scan.close();
    }
}
