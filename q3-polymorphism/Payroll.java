// Name: <Your Full Name> | Student ID: <Your Student ID> | Question 3: Polymorphism

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Overloaded: same name, different parameter lists (compile-time polymorphism)
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100.0;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return e.getName() + " worked " + h.getHoursWorked() + " hours.";
        } else if (e instanceof CommissionEmployee c) {
            return e.getName() + " sold GHS " + String.format("%.2f", c.getSalesTotal()) + ".";
        } else {
            return e.getName() + " is on a fixed amount.";
        }
    }
}
