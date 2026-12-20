package array;
import java.util.*;
public class targetarray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int[] a= new int[n];
		for(int i=0;i<n;i++) {
			 a[i]=sc.nextInt();
			}
		System.out.print("Enter a target:");
		int target=sc.nextInt();
		int n1=0;
		boolean b=false;
		for(int i=0;i<n;i++) {
			if(a[i]==target) {
				b=true;
				n=i;
			}
			
	         sc.close();
		}
		if(b=true) {
			System.out.println("Found At Index "+n1);
		}
		else {
			System.out.println("Not Found");
		}
		
	}
}