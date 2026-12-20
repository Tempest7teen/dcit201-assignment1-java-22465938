// Name: Alvin Dziedzorm Avevor
// Student ID: 22465938
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Vehicle("GR-1234-24", 15, 5.00),
                new Trotro("GT-5678-23", 18, 3.00, "Madina - Circle"),
                new Taxi("GE-2468-22", 10.00, true),
                new Taxi("GW-1357-21", 10.00, false),
                new IntercityBus("GN-9090-24", 50, 20.00, "STC"),
                new VipBus("GS-4321-25", 40, 30.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName());
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
            System.out.println();
        }
    }
}