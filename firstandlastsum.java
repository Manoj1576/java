package placement;
import java.util.*;
import java.io.*;

class firstandlastsum
{
	public static void main (String[] args) throws java.lang.Exception
	{
		 Scanner sc=new Scanner(System.in);
		 int T=sc.nextInt();
		 while(T-->0){
		     int n=sc.nextInt();
		     int last=n%10;
		     while(n>=10){
		         n=n/10;
		     }
		     int first=n;
		     int sum=first+last;
		     System.out.println(sum);
		 }
sc.close();
	}
}
