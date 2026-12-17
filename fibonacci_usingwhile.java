package placement;

import java.util.Scanner;

public class fibonacci_usingwhile {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		int f=0,s=1,c=3;
		System.out.print(f+" "+s+" ");
		while (c<=n) {
			int res=f+s;
			System.out.print(res+" ");
			f=s;
			s=res;
			c++;
			
		}
        sc.close();
	}

}
