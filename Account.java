package oops;

public class Account {
      int accNo;
      String name;
      String accType;
      double balance;
      Account(){
    	  accNo=0;
    	  name="unknown";
    	  accType="nil";
    	  balance=0.0;
      }
      Account(int accNo, String name, String accType, double balance){
    	  this.accNo=accNo;
    	  this.name=name;
    	  this.accType=accType;
    	  this.balance=balance;
      }
      void display() {
    	  System.out.println(accNo+" "+name+" "+accType+" "+balance);
      }
	public static void main(String[] args) {
		Account test=new Account();
		Account a=new Account(1021,"Manoj","Savings",1000.0);
		Account b=new Account(1022,"Kishore","Savings",100.0);
		test.display();
		a.display();
		b.display();
		Account[] s=new Account[3];
		int ind=0;
		s[ind++]=new Account(1023,"mugil","current",999.0);
		s[ind++]=new Account(1024,"kumar","current",400.0);
		s[ind++]=new Account(1025,"yasin","Savings",9.0);
        for(int i=0;i<s.length;i++) {
        	s[i].display();
        }
	}

}
