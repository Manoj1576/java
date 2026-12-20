package array;

import java.util.Scanner;

public class secondlargestandsmallest {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int[] n=new int[a];
		for(int i=0;i<a;i++) {
			n[i]=sc.nextInt();
		}
		int lar=n[0];
		int seclar=n[0];
		int small=n[0];
		int secsmall=n[0];
		for(int i=0;i<a;i++) {
			if(n[i]>lar) {
				seclar=lar;
				lar=n[i];
			}
			else if(n[i]>seclar) {
				seclar=n[i];
			}
		}
		for(int i=0;i<a;i++) {
			if(n[i]<small) {
				secsmall=small;
				small=n[i];
			}
			else if(n[i]>secsmall) {
				secsmall=n[i];
	}

		}
		System.out.println("SecondLargest="+seclar);
		System.out.println("SecondSmallest="+secsmall);
		sc.close();
}
}