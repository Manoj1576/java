package array;
import java.util.*;
public class oddeven {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] a= new int[n];
		for(int i=0;i<n;i++) {
			 a[i]=sc.nextInt();
			}
		int oddsum=0,evensum=0;
		for(int i=0;i<n;i++) {
			if(a[i]%2==0) {
				evensum+=a[i];
			}
			else {
				oddsum+=a[i];
			}
			System.out.println(oddsum+" "+evensum);
		}
		
		sc.close();

	}

}
