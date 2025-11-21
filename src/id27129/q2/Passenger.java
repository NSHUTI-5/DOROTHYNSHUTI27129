package id27129.q2;

public class Passenger extends CabinCrew {
    private String passengerName;
    private int age;
    public Passenger(int id, String airportName, String airportCode, String airlineName, String airlineCode,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift,
                     String passengerName, int age) {
        super(id, airportName, airportCode, airlineName, airlineCode, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift);
        if (age <= 0) throw new IllegalArgumentException("age>0");
        this.passengerName = passengerName; this.age = age;
    }
    public String getPassengerName(){return passengerName;}
}
