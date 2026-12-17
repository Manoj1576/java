package placement;

import java.util.Scanner;

public class gretest_number {

	public static void main(String[] args) {
		Scanner sc =new Scanner(System.in);
	    System.out.println("Enter a m1:");
	    int m1=sc.nextInt();
	    System.out.println("Enter a m2:");
	    int m2=sc.nextInt();
	    System.out.println("Enter a m3:");
	    int m3=sc.nextInt();
	    
	    if(m1>=m2 && m1>=m3) {
	    	System.out.println(m1);
	    }
	    else if(m2>=m1 && m2 >= m3) {
            System.out.println("Greatest Number = " + m2);
        }
        else {
            System.out.println("Greatest Number = " + m3);
        }
	    sc.close();
	}
	}
