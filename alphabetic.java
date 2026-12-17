package placement;
import java.util.Scanner;
public class alphabetic {
	 public static void main(String[] args) {
   Scanner sc=new Scanner(System.in);
   System.out.println("Enter a letter:");
   char ch=sc.next().charAt(0);
   if((ch>='A' && ch<='Z')|| (ch>='a'&&ch<='z')){
	   System.out.println("Given letter is Alphabetic");
   }
   else if(ch>='0'&&ch<='9') {
	   System.out.println("Its a number");
   }
   else {
	   System.out.println("Its a specific Symbol");
   }
   sc.close();
	 }
}
