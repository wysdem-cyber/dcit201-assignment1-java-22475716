// Name: Lewis-Sottie Emmanuella Edem Afie
// Student ID: 22574716
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Legon"),
            new Taxi("GW-5678-23", 5.00, true),
            new IntercityBus("AS-9012-22", 45, 20.00, "STC"),
            new VipBus("GT-3456-25", 30, 20.00, "VIP", true)
        };

        System.out.println("--- Fares for a 20 km trip ---");
        for (Vehicle v : vehicles) {
            print(v);
        }

        System.out.println("--- Other cases ---");
        print(new Taxi("GE-1111-21", 5.00, false));
        print(new VipBus("GN-2222-20", 30, 20.00, "VIP", false));

        IntercityBus bus = new IntercityBus("AS-3333-19", 45, 20.00, "STC");
        System.out.println("getCompany(): " + bus.getCompany());
        System.out.println("getRegistrationNumber(): " + bus.getRegistrationNumber());
        System.out.println("getCapacity(): " + bus.getCapacity());
    }

    private static void print(Vehicle v) {
        System.out.println(v.getDetails());
        System.out.printf("Fare: GHS %.2f%n", v.calculateFare(20));
    }
}
