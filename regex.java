package strings;
import java.util.regex.*;
public class regex {

	public static void main(String[] args) {
//	    mobile
		String t="9566901576";
		boolean b=(t.matches("^[6-9]\\d{9}$"));
		System.out.println(b);
//      mail 
		String g="manoj1576manoj@gmail.com";
		boolean br=(g.matches("^[a-zA-Z0-9]+@[a-z]+\\.com$"));
		System.out.println(br);
//		password
		String p="Manoj.1576";
		boolean pw=(p.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[@#$%^&+=!.]).{8,}"));
		System.out.println(pw);
		
	}
}
