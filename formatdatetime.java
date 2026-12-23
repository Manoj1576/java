package strings;
import java.time.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
public class formatdatetime {

	public static void main(String[] args) {
		LocalDateTime t=LocalDateTime.of(2026,12,23,19,35);
		System.out.println(t.format(DateTimeFormatter.ofPattern("EEEE dd-MM-yy")));
		System.out.println(t.format(DateTimeFormatter.ofPattern("hh:mm a")));
		
		String s="15-01-2025 10.30 PM";
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd-MM-yyyy hh.mm a",Locale.ENGLISH);
		LocalDateTime d=LocalDateTime.parse(s,f);
		System.out.println(d);
		
	    
	}

}
