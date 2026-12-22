package strings;
import java.util.*;
public class validemail {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String t=sc.nextLine();
		boolean b=(t.matches("^[a-zA-Z0-9]+@[a-z]+\\.com$"));
		System.out.println(b);
	}

}
