package strings;
import java.time.*;
import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;

public class DOB {
	public static void main(String[] args) {
		LocalDateTime t=LocalDateTime.now();
		LocalDateTime t1=LocalDateTime.of(2006, 9, 06,10,45);
		// period
		Period p=Period.between(t1.toLocalDate(),t.toLocalDate());
		System.out.println(p.getYears()+" "+p.getMonths()+" "+p.getDays());
		// duration
		Duration d=Duration.between(t1,t);
		System.out.println(d.toHours());
		

	}

}
