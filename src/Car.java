public class Car implements Vehicle {
    private String model;
    private int days;
    private final double DAILY_RATE = 50;

    public Car(String model, int days) {
        this.model = model;
        this.days = days;
    }

    @Override
    public double calculateRentalCost() {
        return days * DAILY_RATE;
    }

    @Override
    public void displayDetails() {
        System.out.println("Car Model: " + model);
        System.out.println("Daily Rental Rate: $" + DAILY_RATE);
        System.out.println("Rental Cost: $" + calculateRentalCost());
    }
}