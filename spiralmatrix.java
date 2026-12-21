package twodarray;
import java.util.*;
public class spiralmatrix {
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
		int left=0;
		int right=n[0].length-1;
		int top=0;
		int bottom=n.length-1;
        while (top<=bottom && left<=right){
            for (int j=left;j<=right;j++) {
                System.out.print(n[top][j] + " ");
            }
            top++;
            for (int i=top;i<=bottom;i++){
                System.out.print(n[i][right] + " ");
            }
            right--;
            if(top<=bottom) {
                for (int j=right;j>=left;j--){
                    System.out.print(n[bottom][j] + " ");
                }
                bottom--;
            }
            if(left<=right){
                for (int i=bottom;i>=top;i--) {
                    System.out.print(n[i][left] + " ");
                }
                left++;
            }
        }
        sc.close();
            }
}