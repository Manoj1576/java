package oops;

class car {
    String brand = "Honda";
    void start() {
        System.out.println("Vehicle Started");
    }
}
class Carr extends car {
    void display() {
        System.out.println("Brand: " + brand);
        start();
    }
}
public class hello {
	public static void main(String[] args) {
		 Carr c = new Carr();
	     c.display();

	}

}
