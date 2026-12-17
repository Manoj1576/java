package placement;
import java.util.Scanner;

public class prime_usingwhile {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter the limit: ");
        int n = sc.nextInt();
        int i = 2;
        while (i <= n) {
            int j = 1;
            int count = 0;
            while (j <= i) {
                if (i % j == 0) {
                    count++;
                }
                j++;
            }
            if (count == 2) {
                System.out.println(i);
            }
            i++;
        }
        sc.close();
	}

}
