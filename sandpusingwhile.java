package placement;
import java.util.*;
public class sandpusingwhile {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
        int n=sc.nextInt();
        int count=0;
        int sum=0;
        int pr=1;
        while(n>0) {
        	int rem=n%10;
        	sum=sum+rem;
        	pr=pr*rem;
        	n/=10;
        	count++;
        }
        System.out.println(sum+" "+pr);
        System.out.println(count);
        sc.close();
	}

}
