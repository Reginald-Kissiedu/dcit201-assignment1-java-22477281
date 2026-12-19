// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Esi Owusu", "S001", 4500.00),
            new HourlyEmployee("Yaw Darko", "H001", 20.00, 180),
            new CommissionEmployee("Abena Asare", "C001", 2000.00, 30000.00, 0.05),
            new Intern("Nana Addo", "I001")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
        System.out.printf("Default bonus (10%%) for %s: GHS %.2f%n",
                staff[1].getName(), Payroll.calculateBonus(staff[1]));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n%n",
                staff[1].getName(), Payroll.calculateBonus(staff[1], 15));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
