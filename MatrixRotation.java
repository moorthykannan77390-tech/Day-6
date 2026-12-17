
import java.util.Scanner;

public class MatrixRotation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;
        System.out.print("Enter matrix size: ");
        n = sc.nextInt();

        int[][] a = new int[n][n];
        int[][] rotate = new int[n][n];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Rotate matrix by 90 degrees
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rotate[j][n - 1 - i] = a[i][j];
            }
        }

        System.out.println("Rotated Matrix:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(rotate[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
