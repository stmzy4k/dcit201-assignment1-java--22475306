//  Richmond Azuntaaba
// 22475306
// Question 2

import java.util.Locale;

public class Trotro extends Vehicle{
    public static final double TROTRO_RATE_PER_KM = 0.80;
    private final String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route){
        super(registrationNumber, capacity, baseFare);
        this.route = route;

    }
    public String getRoute(){
        return route;
    }
    

    @Override
    public double calculateFare(double km){
        return baseFare + TROTRO_RATE_PER_KM *km;
    }

    
    @Override
    public String getDetails(){
       return String.format(Locale.US, "%s | Route: %s", super.getDetails(), route);

    }
}