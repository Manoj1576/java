package placement;
import java.util.Scanner;
public class usingbreak {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		for(int i=0;i<=n;i++) {
			if(i==n) {
				break;
			}
			else {
				System.out.println(i);
			}
		}
		sc.close();
	}
}
