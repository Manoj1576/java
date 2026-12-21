package strings;
import java.util.*;
class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        while (T-- > 0) {
           String s=sc.next();
           String s1=sc.next();
           String M="";
           for(int i=0;i<5;i++){
               if(s.charAt(i)==s1.charAt(i)){
                   M+="G";
               }
               else{
                   M+="B";
               }
           }
           System.out.println(M);
        }
        sc.close();
	}
}
