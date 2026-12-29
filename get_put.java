package oops;

class employee{
	String name;
	int id;
	String collage;
	employee(String name,int id){
		this.name = name;
		this.id=id;
	}
	
	void display() {
		System.out.println("name :"+this.name);
	}
	
	void set(String collage) {
		this.collage=collage;
	}
	
	String get() {
		return this.collage;
	}
	
}

public class get_put {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		employee e1=new employee("manoj",1);
		employee e2=new employee("yasin",2);
		e1.display();
		e2.display();
		e1.set("kgisl");
		String c=e1.get();
		System.out.println(c);

	}

}