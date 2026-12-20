// Name: Alvin Dziedzorm Avevor
// Student ID: 22465938
// Question 2: Inheritance

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String reg, int capacity, double baseFare, String company) {
        super(reg, capacity, baseFare);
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