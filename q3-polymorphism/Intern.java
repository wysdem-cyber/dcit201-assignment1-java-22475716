// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 3

public class Intern extends Employee {
    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND);
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
