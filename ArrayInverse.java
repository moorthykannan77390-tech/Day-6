
import java.util.Scanner;

public class ArrayInverse {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double[][] a = new double[2][2];
        double[][] inv = new double[2][2];

        System.out.println("Enter 4 matrix elements:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                a[i][j] = sc.nextDouble();
            }
        }

        double det = a[0][0] * a[1][1]
                   - a[0][1] * a[1][0];

        if (det == 0) {
            System.out.println("Inverse does not exist");
        } else {

            inv[0][0] = a[1][1] / det;
            inv[0][1] = -a[0][1] / det;
            inv[1][0] = -a[1][0] / det;
            inv[1][1] = a[0][0] / det;

            System.out.println("Inverse Matrix:");

            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    System.out.printf("%.2f ", inv[i][j]);
                }
                System.out.println();
            }
        }

        sc.close();
    }
}
