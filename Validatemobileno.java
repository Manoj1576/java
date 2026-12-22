package strings;
import java.util.*;
public class Validatemobileno {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String t=sc.nextLine();
		boolean b=(t.matches("^[6-9]\\d{9}$"));
		System.out.println(b);
   }
}