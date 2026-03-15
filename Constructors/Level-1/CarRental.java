class CarRental {
    String customerName;
    String carModel;
    int rentalDays;
    double costPerDay;

    CarRental() {
        customerName = "Unknown Customer";
        carModel = "Standard";
        rentalDays = 1;
        costPerDay = 1000;   
    }

    CarRental(String customerName, String carModel, int rentalDays, double costPerDay) {
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
        this.costPerDay = costPerDay;
    }

    double calculateTotalCost() {
        return rentalDays * costPerDay;
    }

    void displayRentalDetails() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Car Model: " + carModel);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Cost per Day: ₹" + costPerDay);
        System.out.println("Total Cost: ₹" + calculateTotalCost());
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {

        // Using Default Constructor
        CarRental rental1 = new CarRental();
        rental1.displayRentalDetails();

        CarRental rental2 = new CarRental("Priya Sharma", "SUV", 5, 2000);
        rental2.displayRentalDetails();
    }
}