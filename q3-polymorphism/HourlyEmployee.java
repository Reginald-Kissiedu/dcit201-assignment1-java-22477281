// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 3: Polymorphism

public class HourlyEmployee extends Employee {
    private double hourlyRate;
    private double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHourlyRate() { return hourlyRate; }
    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        if (hoursWorked <= 160) {
            return hoursWorked * hourlyRate;
        }
        double overtime = hoursWorked - 160;
        return 160 * hourlyRate + overtime * hourlyRate * 1.5;
    }

    @Override
    public String getRole() { return "Hourly"; }
}
