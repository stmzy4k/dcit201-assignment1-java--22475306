// Richmond Azuntaaba
// 22475306
// Question 2

import java.util.Locale;

public class VipBus extends IntercityBus {
    public static final double VIP_FARE_MULTIPLIER = 1.5;

    private final boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;

    }
    public boolean hasWifi(){
        return hasWifi;
    }

    @Override
    public double calculateFare(double km){
        return super.calculateFare(km) * VIP_FARE_MULTIPLIER;

    }
    @Override
    public String getDetails(){
        String wifiStatus = hasWifi ? "Yes" : "No";
        return String.format(Locale.US, "%s | Wi-Fi: %s", super.getDetails(), wifiStatus);
        
    }
}