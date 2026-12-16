import java.util.Scanner;

public class RotateMatrix90 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter matrix size (N for an N x N matrix): ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Matrix size must be positive.");
            sc.close();
            return;
        }

        int[][] matrix = new int[n][n];
        int[][] rotated = new int[n][n];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        // A 90-degree clockwise rotation moves [i][j] to [j][n - 1 - i].
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                rotated[j][n - 1 - i] = matrix[i][j];
            }
        }

        System.out.println("Rotated matrix (90 degrees clockwise):");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(rotated[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
