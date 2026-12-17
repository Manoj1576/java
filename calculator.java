package placement;
import java.util.*;
public class calculator {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a First num:");
		double num1=sc.nextDouble();
		System.out.println("Enter Operator +,-,*,/,%");
		char op=sc.next().charAt(0);
		System.out.println("Enter a second num:");
		double num2=sc.nextDouble();
		switch(op) {
		case '+':
			System.out.println("Result="+(num1+num2));
			break;
		case'-':
			System.out.println("Result="+(num1-num2));
			break;
		case'*':
			System.out.println("Result="+(num1*num2));
			break;
		case'/':
			System.out.println("Result="+(num1/num2));
			break;
		case'%':
			System.out.println("Result="+(num1%num2));
			break;
		default:
            System.out.println("Invalid operator.");
     
    }

sc.close();
	}
    

}
