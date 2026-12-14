public class Car implements Vehicle {

    private String model;
    private int days;
    private double rate = 50;

    public Car(String model, int days){
        this.model = model;
        this.days = days;
    }

    @Override
    public double calculateRentalCost(){
        return days * rate;
    }

    @Override
    public void displayDetails(){
        System.out.println("Car Model: " + model);
        System.out.println("Daily Rental Rate: $" + rate);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}