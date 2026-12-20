package array;
import java.util.*;
public class largestandsmallest {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int[] n=new int[a];
		for(int i=0;i<a;i++) {
			n[i]=sc.nextInt();
		}
		int max=Integer.MIN_VALUE;
		int min=Integer.MAX_VALUE;
		for(int i=0;i<a;i++) {
			if(n[i]>max) {
				max=n[i];
			}
		}
		System.out.println("Largest "+max);
		
		for(int i=0;i<a;i++) {
			if(n[i]<min) {
				min=n[i];
			}
		}
		System.out.println("Smallest "+min);
		sc.close();
	}

}
