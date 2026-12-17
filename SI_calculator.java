package placement;
import java.util.Scanner;
public class SI_calculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter Principal Amount: ");
        double P = sc.nextDouble();
        System.out.print("Enter Rate of Interest: ");
        double R = sc.nextDouble();
        System.out.print("Enter Time (in years): ");
        double N = sc.nextDouble();
        double SI = (P * N * R) / 100;
        System.out.println("Simple Interest = " + SI);

        sc.close();
	}

}