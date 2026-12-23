package strings;
import java.time.*;
import java.time.LocalTime;
import java.time.ZoneId;

public class date {

	public static void main(String[] args) {
		LocalTime t0=LocalTime.now();
		LocalTime t=LocalTime.now(ZoneId.of("Asia/Kolkata"));
		LocalTime t1=LocalTime.of(10, 45);
		System.out.println(t0);
		System.out.println(t);
		System.out.println(t1);
		t0=t0.plusHours(5);
		System.out.println(t0);
		
	}

}
