package array;
import java.util.*;
public class rightrotation {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int[] n=new int[a];
		for(int i=0;i<a;i++) {
			n[i]=sc.nextInt();
		}
		int k=sc.nextInt();
		k=k%a;
		  for (int r=0;r<k;r++) {
	            int last =n[a-1];
		  
		for (int i=a-1;i>0;i--) {
            n[i] = n[i-1];
        }
        n[0]=last;
		  }
        for(int i=0;i<a;i++) {
            System.out.print(n[i] + " ");
    }
        sc.close();
  }
}
