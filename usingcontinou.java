package placement;
import java.util.Scanner;
public class usingcontinou {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		for(int i=0;i<=n;i++) {
			if(i%2==0) {
				System.out.println("even:"+i);
				
				
			}
			else {
				System.out.println("odd:"+i);
			}

	}
		sc.close();

}
}
