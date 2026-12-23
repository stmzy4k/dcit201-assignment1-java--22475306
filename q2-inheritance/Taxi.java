// Richmond Azuntaaba
// 22475306
// Question 2

import java.util.Locale;

public class Taxi extends Vehicle{
    public static final int TAXI_CAPACITY = 4;
    public static final double AC_SURCHARGE_MULTIPLIER = 1.20;

    private final boolean airConditioned;

    public Taxi(String reg, double baseFare, boolean airConditioned){
        super(reg, TAXI_CAPACITY, baseFare);
        this.airConditioned = airConditioned;

    }
    public boolean isAirConditioned(){
        return airConditioned;
    }

    @Override
    public double calculateFare(double km){
        double fare = super.calculateFare(km);
        if (airConditioned){
            fare *= AC_SURCHARGE_MULTIPLIER;
        }
        return fare;
    }

    @Override
    public String getDetails(){
        String acStatus = airConditioned ? "Yes" : "No";
        return String.format(Locale.US, "%s | A/C: %s", super.getDetails(), acStatus);

    }
}
