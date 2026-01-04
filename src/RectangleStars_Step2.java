import java.util.Scanner;

public class RectangleStars_Step2 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scan.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scan.nextInt();

        // STEP 2: Set Up the Outer Loop (Rows)
        for (int i = 0; i < rows; i++) {
            System.out.println("Row " + i);
        }

        scan.close();
    }
}
