package twodarray;
import java.util.*;
public class tansposeof2darray {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int n[][]=new int [a][b];
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
			   n[i][j]=sc.nextInt();
			}
		}
		for(int j=0;j<b;j++) {
			for(int i=0;i<a;i++) {
				System.out.print(n[i][j]+" ");
			}
			System.out.println();
		}
sc.close();
	}

}
