package twodarray;
import java.util.*;
public class matrix {
	public static void main(String[]arg) {
	 Scanner sc = new Scanner(System.in);
     System.out.print("Enter rows: ");
     int a=sc.nextInt();
     System.out.print("Enter columns: ");
     int b= sc.nextInt();

     if (a!= 2 || b!= 2) {
         System.out.println("Only 2x2 matrix is supported");
     } else {

         int[][] n= new int[a][b];

         System.out.println("Enter matrix elements:");

         for (int i = 0; i < a; i++) {
             for (int j = 0; j < b; j++) {
                 n[i][j] = sc.nextInt();
             }
         }

         int det = (n[0][0] * n[1][1]) -
                   (n[0][1] * n[1][0]);

         if (det == 0) {
             System.out.println("Inverse does not exist");
         } else {

             System.out.println("Inverse matrix:");

             System.out.println((double) n[1][1] / det + " " +
                                (double) -n[0][1] / det);

             System.out.println((double) -n[1][0] / det + " " +
                                (double) n[0][0] / det);
         }
     }

     sc.close();
}
}
