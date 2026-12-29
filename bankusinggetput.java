package oops;
class account {
	private int accNo;
	private String name;
	private String acctype;
	private double balance;
	account(){
		accNo = 0;
		name = "unknown";
		acctype ="nil";
		balance=0.0;
	}
	account(int accNo,String name,String acctype, double balance){
		this.accNo = accNo;
		this.name = name;
		this.acctype = acctype;
		this.balance = balance;
	}
	void display() {
		System.out.println(this.accNo);
		System.out.println(this.name);
		System.out.println(this.acctype);
		System.out.println(this.balance);
	}
	public void setname(String name) {
		this.name=name;
	}
	public String getname() {
		return name;
	}
	public void setbalance(double balance) {
		this.balance=balance;
	}
	public double getbalance() {
		return balance;
	}
	
}

public class bankusinggetput {

	public static void main(String[] args) {
		
		account[] ar = new account[3];
		int i =0;
		ar[i++]=new account(1,"varma","savings",1200.0);
		ar[i++] =new account(2,"vasan","buisness",1350.0);
		ar[i++] =new account(3,"vasa","buisness",1350.0);
		account a = new account();
		a.setname("MANOJ");
		a.setbalance(5000.0);
		System.out.println(a.getname());
		System.out.println(a.getbalance());
	}

}