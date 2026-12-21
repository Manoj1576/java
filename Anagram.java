package strings;
import java.util.*;
public class Anagram {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

        System.out.println("Enter first string:");
        String s = sc.nextLine();

        System.out.println("Enter second string:");
        String t = sc.nextLine();

        if (s.length() != t.length()) {
            System.out.println("Not Anagram");
        }
        else {
            char[] a = s.toCharArray();
            char[] b = t.toCharArray();

            Arrays.sort(a);
            Arrays.sort(b);

            boolean isAnagram = true;

            for (int i = 0; i < a.length; i++) {
                if (a[i] != b[i]) {
                    isAnagram = false;
                    break;
                }
            }

            if (isAnagram) {
                System.out.println("Anagram");
            }
            else {
                System.out.println("Not Anagram");
            }
        }

        sc.close();

	}

}
