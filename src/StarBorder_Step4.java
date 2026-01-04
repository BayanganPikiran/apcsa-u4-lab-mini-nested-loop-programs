import java.util.Scanner;

public class StarBorder_Step4 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scan.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scan.nextInt();

        // STEP 2–3: Nested Loops
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                // STEP 4: Apply the Border Condition
                boolean isBorder =
                        (i == 0 || i == rows - 1 || j == 0 || j == cols - 1);

                System.out.print(isBorder ? "*" : ".");
            }

            System.out.println();
        }

        scan.close();
    }
}
