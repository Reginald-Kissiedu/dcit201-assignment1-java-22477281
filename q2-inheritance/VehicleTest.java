// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-0001-24", 10, 5.00),
            new Trotro("GR-1234-24", 15, 2.00, "Circle - Madina"),
            new Taxi("GT-5678-23", 10.00, true),
            new Taxi("GT-9999-23", 10.00, false),
            new IntercityBus("AS-4321-22", 60, 20.00, "OA Travel"),
            new VipBus("GW-7777-25", 45, 20.00, "VIP Jeoun", true)
        };

        double km = 20;
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("  Fare for %.0f km: GHS %.2f%n%n", km, v.calculateFare(km));
        }
    }
}
