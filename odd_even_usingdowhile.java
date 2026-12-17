package placement;
import java.util.Scanner;

public class odd_even_usingdowhile {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int i=sc.nextInt();
		do {
            System.out.println(i);
        } while (false);
		if (i % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
        sc.close();
	}

}