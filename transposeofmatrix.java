package twodarray;
import java.util.Scanner;

public class transposeofmatrix{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = sc.nextInt();
        int colms = sc.nextInt();
        int[][] matrix = new int[rows][colms];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < colms; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        int[][] trans = new int[colms][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < colms; j++) {
                trans[j][i] = matrix[i][j];
            }
        }
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < colms; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("Transpose Matrix:");

        for (int i = 0; i < colms; i++) {
            for (int j = 0; j < rows; j++) {
                System.out.print(trans[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}