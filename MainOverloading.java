package oops1;

public class MainOverloading {

	public static void main(String[] args) {
		 AccountOverloading a = new AccountOverloading();
	        a.deposit(2000);
	        a.deposit(3000, "Salary");
	        a.deposit(1500, "Cash Deposit", 101);
	        a.withdraw(1000);
	        a.withdraw(2000, "Shopping");
	        a.withdraw(500, "Food", 1234);

	}

}
