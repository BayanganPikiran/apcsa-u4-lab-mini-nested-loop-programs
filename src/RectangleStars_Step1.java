import java.util.Scanner;

public class RectangleStars_Step1 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = scan.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = scan.nextInt();

        // Optional confirmation
        System.out.println("Rows: " + rows + ", Columns: " + cols);

        scan.close();
    }
}
