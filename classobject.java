package oops;
	class Student {
	    String name;
	    int rollno;

	    void display() {
	        System.out.println("Name: " + name);
	        System.out.println("Roll No: " + rollno);
	    }
	}

	public class classobject {
	    void display() {
	        Student std = new Student();
	        std.name = "Manoj";
	        std.rollno = 159;
	        std.display();
	    }

	    public static void main(String[] args) {
	        classobject obj = new classobject();
	        obj.display();
	    }
}
