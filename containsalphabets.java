package strings;
import java.util.Scanner;
public class containsalphabets {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		if(s.matches("^[a-zA-Z]")) {
			System.out.println("Only alphabets");
		}
		else {
			System.out.println("Not only alphabets");
		}
      sc.close();
	}

}
