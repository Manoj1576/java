package placement;
import java.util.Scanner;
public class EL_calculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a basic salary:");
		double s=sc.nextDouble();
		double hra=s*20/100;
		double da=s*10/100;
		double gross =s+hra+da;
		System.out.println("Basic Salary:"+s);
		System.out.println("HRA:"+hra);
		System.out.println("DA:"+da);
		System.out.println("gross:"+gross);
sc.close();
	}

}
