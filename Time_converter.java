package placement;
import java.util.*;
public class Time_converter {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a seconds:");
		int ts=sc.nextInt();
		int hr=ts/3600;
		int remainingsec=ts%3600;
		int min=remainingsec/60;
		int sec=remainingsec%60;
		
		System.out.println("Hours: " + hr);
        System.out.println("Minutes: " + min);
        System.out.println("Seconds: " + sec);

sc.close();
		}

}
