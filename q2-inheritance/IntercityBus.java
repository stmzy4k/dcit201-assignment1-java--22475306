// Richmond Azuntaaba
// 22475306
// Question 2

import java.util.Locale;

public class IntercityBus extends Vehicle {
    private final String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company){
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany(){
        return company;
    }

    @Override
    public String getDetails(){
        return String.format(Locale.US, "%s | Company: %s", super.getDetails(), company);

    }
    
}