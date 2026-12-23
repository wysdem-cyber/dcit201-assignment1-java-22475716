// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akua Owusu", "S001", 4500),
            new HourlyEmployee("Yaw Darko", "H002", 20, 172),
            new CommissionEmployee("Efua Asante", "C003", 2000, 30000, 0.05),
            new Intern("Kwame Ofori", "I004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default (10%%): GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("Custom (15%%): GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }

        System.out.println("--- No overtime ---");
        System.out.println(new HourlyEmployee("Adwoa Sarpong", "H005", 20, 160));
        System.out.println(new HourlyEmployee("Kojo Appiah", "H006", 20, 100));
    }
}
