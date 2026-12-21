package strings;
import java.util.*;
class convertwordtotiltecase
{
    public static void main(String[] args) throws java.lang.Exception
    {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        sc.nextLine();
        while (T--> 0) {
            String s = sc.nextLine();
            String[] words = s.split(" ");
            String result = "";
            for (int i = 0; i < words.length; i++) {
                String word = words[i];
                if (word.equals(word.toUpperCase())) {
                    result += word;
                }
                else {
                    result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
                }
                if (i < words.length - 1) {
                    result += " ";
                }
            }
            System.out.println(result);
        }
sc.close();
    }
}