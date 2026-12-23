// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 2

public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
