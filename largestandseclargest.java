package array;
import java.util.Scanner;

public class largestandseclargest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        while (t--> 0) {
            int n = scanner.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = scanner.nextInt();
            }
            int max = Integer.MIN_VALUE;
            int secmax = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                if (a[i] > max) {
                    secmax = max;
                    max = a[i];
                }
                else if (a[i] != max && a[i] > secmax) {
                    secmax = a[i];
                }
            }
           
            int maxSum = max + secmax;
            System.out.println(maxSum);

        }
        scanner.close(); 
        
    }
   
}