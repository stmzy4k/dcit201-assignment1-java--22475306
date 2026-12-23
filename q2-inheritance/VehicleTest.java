// Richmond Azuntaaba
// 22475306
// Question 2

import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args){
        double distanceKm = 20.0;

        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.00, "Circle - Madina"),
            new Taxi("GW-4512-23", 10.00, true),
            new IntercityBus("GT-8821-22", 45, 25.00, "STC"),
            new VipBus("GR-9901-24", 36, 35.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : fleet){
            double fare = vehicle.calculateFare(distanceKm);
            System.out.printf(Locale.US, "%s | %.0f km Fare: GHS %.2f%n",vehicle.getDetails(), distanceKm, fare);
        }
    }
}