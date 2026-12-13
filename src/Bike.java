public class Bike implements Vehicle {
    private String brand;
    private int hour;
    private final double HOURLY_RATE = 10;

    public Bike(String brand, int hour) {
        this.brand = brand;
        this.hour = hour;

    }

    @Override
    public double calculateRentalCost(){
        return hour * HOURLY_RATE;
    }


    @Override
    public void displayDetails(){
        System.out.println("Bike Brand: " + brand);
        System.out.println("Hourly Rental Rate: $" + HOURLY_RATE);
        System.out.println("Rental Cost: $" +calculateRentalCost());
    }
}
