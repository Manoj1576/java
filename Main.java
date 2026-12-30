package oops1;

public class Main {

	public static void main(String[] args) {
        Car c = new Car("BMW", "X5", 2025, 180,
                2000.0, true, 5, "Petrol");
        Car c2 = new Car("Audi", "A6", 2024, 200,
                 2500.0, true, 5, "Diesel");
        Bike b = new Bike("Yamaha", "R15", 2025, 150,
                  800.0, true, 155, "Sports");
        Bike b2 = new Bike("Royal Enfield", "Classic 350", 2024, 120,
                   1000.0, true, 350, "Cruiser");

         c.displayCarDetails();
         c2.displayCarDetails();
         b.displayBikeDetails();
         b2.displayBikeDetails();
	}

}
