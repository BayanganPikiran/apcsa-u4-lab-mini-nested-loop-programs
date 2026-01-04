import java.util.Scanner;

public class StarBorder_Step3 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scan.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scan.nextInt();

        // STEP 2: Outer Loop
        for (int i = 0; i < rows; i++) {

            // STEP 3: Inner Loop (Columns)
            for (int j = 0; j < cols; j++) {
                System.out.print("(" + i + "," + j + ") ");
            }

            System.out.println();
        }

        scan.close();
    }
}
