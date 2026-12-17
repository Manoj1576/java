package placement;
import java.lang.Math;
public class armstrongnum {

	public static void main(String[] args) {
		int n=153;
		int t=n;
		int count=0;
		int t1=n;
		while(t1>0) {
			t1=t1/10;
			count++;
		}
		int res=0;
		while(t>0) {
			int rem=t%10;
			res=res+(int)Math.pow( rem,count);
			 t = t / 10;
			
		}
		if(n==res) {
			System.out.println("Armstrong");
		}
		else {
			System.out.println("Not Armstrong");
		}

	}

}
