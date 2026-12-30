package oops1;

public class Transport {
    String brand;
    String model;
    int year;
    int speed;
    
    double rentalPrice;
    boolean availability;
    Transport(String brand,String model,int year,int speed,double rentalPrice, boolean availability) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.speed = speed;
        this.rentalPrice = rentalPrice;
        this.availability = availability;
        }
    void displayTransportDetails() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Speed: " + speed);
    }

double getRentalPrice() {
    return rentalPrice;
}
void setRentalPrice(double rentalPrice) {
    this.rentalPrice = rentalPrice;
}
boolean isAvailable() {
    return availability;
}
void setAvailability(boolean availability) {
    this.availability = availability;
}

}
