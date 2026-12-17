package placement;
import java.util.Scanner;
public class age_calculator {

	public static void main(String[] args) {
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter a DOB:");
          int dob=sc.nextInt();
          System.out.println("Enter a Current year:");
          int current=sc.nextInt();
          int age=current-dob;
          System.out.println("Current Age ="+age);
         sc.close();
	}

}
