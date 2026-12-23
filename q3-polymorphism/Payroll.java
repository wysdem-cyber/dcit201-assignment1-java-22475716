// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 3

public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    // Default bonus: 10% of pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // percent is a percentage: 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours.";
        }
        if (e instanceof CommissionEmployee c) {
            return String.format("%s sold GHS %.2f.", c.getName(), c.getSalesTotal());
        }
        return e.getName() + " is on a fixed amount.";
    }
}
