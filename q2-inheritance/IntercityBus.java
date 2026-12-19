// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 2: Inheritance

public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() { return company; }

    // calculateFare() is NOT overridden: it uses the Vehicle formula.

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
