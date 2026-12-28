// Name: Nuvor Lilian Makafui
// Student ID: 22443498
// Question: 2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {
Vehicle[] vehicles = {
    new Vehicle("GR-1234-24", 15, 10.0),
    new Trotro("GR-2345-24", 18, 8.0, "Madina to Accra"),
    new Taxi("GR-3456-24", 4.0, true),
    new IntercityBus("GR-4567-24", 45, 50.0, "STC"),
    new VipBus("GR-5678-24", 30, 80.0, "VIP Jeoun", true)
};
for (Vehicle vehicle : vehicles) {
    System.out.println(vehicle.getDetails());
    System.out.println("Fare for 20 km: GHS " + vehicle.calculateFare(20));
    System.out.println("-------------------------");
}
    }

}