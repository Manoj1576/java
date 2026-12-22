package strings;
import java.util.*;
public class containnumbersornot {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		if(s.matches("^[0-9]")) {
			System.out.println("Only number");
		}
		else {
			System.out.println("Not only number");
		}
      sc.close();
	}

}
