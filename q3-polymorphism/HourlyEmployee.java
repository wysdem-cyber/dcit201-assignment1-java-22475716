// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 3

public class HourlyEmployee extends Employee {
    private static final double NORMAL_HOURS = 160;
    private static final double OVERTIME_FACTOR = 1.5;

    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() {
        return hoursWorked;
    }

    @Override
    public double calculatePay() {
        double normal = Math.min(hoursWorked, NORMAL_HOURS);
        double extra = Math.max(hoursWorked - NORMAL_HOURS, 0);
        return normal * hourlyRate + extra * hourlyRate * OVERTIME_FACTOR;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
