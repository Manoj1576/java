package twodarray;
import java.util.Scanner;
public class sumofdiagonal {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a != b) {
            System.out.println("Diagonal sum requires a square matrix");
        } 
        else {
            int[][] n = new int[a][b];
            System.out.println("Enter array elements:");
            for (int i =0;i<a;i++) {
                for (int j =0;j<b;j++) {
                    n[i][j] = sc.nextInt();
                }
            }
            int sum=0;
            for (int i =0;i<a;i++){
                sum=sum+n[i][i];
            }
            System.out.println("Diagonal Sum = "+ sum);
        }
        sc.close();
	}
}
