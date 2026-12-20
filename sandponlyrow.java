package twodarray;
import java.util.Scanner;
public class sandponlyrow {
	    public static void main(String[]arg) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int n[][]=new int [a][b];
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
			   n[i][j]=sc.nextInt();
			}
	     }
		 for (int i = 0; i < a; i++) {
	            int sum = 0;
	            int product = 1;
	            for (int j = 0; j < b; j++) {
	                sum = sum + n[i][j];
	                product = product * n[i][j];
	            }

	            System.out.println("Row " + (i + 1) + " Sum = " + sum);
	            System.out.println("Row " + (i + 1) + " Product = " + product);
	        }
	        sc.close();
    }
}