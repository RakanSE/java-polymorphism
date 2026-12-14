public class Bike implements Vehicle {

    private String brand;
    private int hour;
    private double rate = 10;

    public Bike(String brand, int hour){
        this.brand = brand;
        this.hour = hour;
    }

    @Override
    public double calculateRentalCost(){
        return hour * rate;
    }

    @Override
    public void displayDetails(){
        System.out.println("Bike Brand: " + brand);
        System.out.println("Hourly Rental Rate: $" + rate);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}