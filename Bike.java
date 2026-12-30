package oops1;

public class Bike extends Transport {
	int engineCapacity;
	String bikeType;

	Bike(String brand, String model, int year, int speed,
		     double rentalPrice, boolean availability,
		     int engineCapacity, String bikeType) {
		    super(brand, model, year, speed, rentalPrice, availability);
		    this.engineCapacity = engineCapacity;
		    this.bikeType = bikeType;
		}

    void displayBikeDetails() {
        displayTransportDetails();
        System.out.println("Engine Capacity: " + engineCapacity);
        System.out.println("Bike Type: " + bikeType);

}

}
