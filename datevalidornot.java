package strings;
import java.time.*;
import java.time.format.*;
public class datevalidornot {

	public static void main(String[] args) {
		String s="25-01-2025";
		DateTimeFormatter f =DateTimeFormatter.ofPattern("dd-MM-yyyy");
		try {
			LocalDate t=LocalDate.parse(s,f);
			System.out.println(t);
			
		}catch(DateTimeParseException e) {
			System.out.println("Invalid");
		}
		
		LocalDateTime t=LocalDateTime.of(2006,9,6,7,45);
		System.out.println(t.format(DateTimeFormatter.ofPattern("EEEE,dd/MM/yyyy hh:mm a")));

	}

}
