package array;
import java.util.Scanner;
public class input {
      public static void main(String[]arg) {
    	  Scanner sc=new Scanner(System.in);
    	  System.out.println("Enter a array size:");
    	  int n=sc.nextInt();
    	  int[] a=new int[n];
    	  for(int i=0;i<a.length;i++) {
    		  a[i]=sc.nextInt();
    		  }
    	  for(int i=0;i<n;i++) {
    		  System.out.println(a[i]+" ");
    	  }
    	  
    	  sc.close();
      }

}
