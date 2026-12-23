package strings;

import java.time.LocalDateTime;

public class datetime {

	public static void main(String[] args) {
		LocalDateTime t=LocalDateTime.now();
		System.out.println(t);
		System.out.println(t.toLocalDate());
		System.out.println(t.toLocalTime());
		LocalDateTime t1=LocalDateTime.of(2025,12,23,10,45,56);
		System.out.println(t1);
		System.out.println(t1.isBefore(t));

	}

}
// dd Day 15
// MM month 01
// MMM Short month name jan
// yyyy year 2026
//HH 24 -hrs 23
//hh 12 -hrs 1
// mm minutes 56
// ss seconds 34
//a AM/PM   AM

