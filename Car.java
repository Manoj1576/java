package oops1;

public class Car extends Transport {
    int seatingCapacity;
    String fuelType;
    Car(String brand, String model, int year, int speed,
    	    double rentalPrice, boolean availability,
    	    int seatingCapacity, String fuelType) {
    	    super(brand, model, year, speed, rentalPrice, availability);
    	    this.seatingCapacity = seatingCapacity;
    	    this.fuelType = fuelType;
    	}

     void displayCarDetails() {
           displayTransportDetails();
           System.out.println("Seating Capacity: " + seatingCapacity);
           System.out.println("Fuel Type: " + fuelType);

         }
}