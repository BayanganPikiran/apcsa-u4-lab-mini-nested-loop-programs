import java.util.Scanner;

public class RightAlignedTriangle_Step1 {

    public static void main(String[] args) {

        // STEP 1: Collect and Store Input
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = scan.nextInt();

        // Optional confirmation
        System.out.println("n = " + n);

        scan.close();
    }
}
