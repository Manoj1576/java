package placement;
import java.util.*;
public class PL_calculator {
		public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        System.out.print("Enter Cost Price: ");
	        double cp = scanner.nextDouble();
	        System.out.print("Enter Selling Price: ");
	        double sp = scanner.nextDouble();
	        if (sp > cp) {
	            System.out.println("Profit: " + (sp - cp));
	        } else if (cp > sp) {
	            System.out.println("Loss: " + (cp - sp));
	        } else {
	            System.out.println("No Profit, No Loss");
	        }
	        scanner.close();
	}

}
