package placement;
import java.util.Scanner;
public class EB_calculator {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        double ratePerUnit = 5.0; 
        System.out.print("Enter units consumed: ");
        double units = scanner.nextDouble();
        double bill = units * ratePerUnit;
        System.out.println("Total Bill: " + bill);
        scanner.close();
	}

}
