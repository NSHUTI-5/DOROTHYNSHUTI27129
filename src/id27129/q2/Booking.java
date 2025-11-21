package id27129.q2;

public class Booking extends Passenger {
    private String bookingDate;
    private String seatNumber;
    private String travelClass; // Economy/Business/First
    public Booking(int id, String airportName, String airportCode, String airlineName, String airlineCode,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age,
                   String bookingDate, String seatNumber, String travelClass) {
        super(id, airportName, airportCode, airlineName, airlineCode, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age);
        if (!"Economy".equalsIgnoreCase(travelClass) && !"Business".equalsIgnoreCase(travelClass) && !"First".equalsIgnoreCase(travelClass))
            throw new IllegalArgumentException("class must be Economy/Business/First");
        this.bookingDate = bookingDate; this.seatNumber = seatNumber; this.travelClass = travelClass;
    }
    public double classMultiplier(){
        if (travelClass.equalsIgnoreCase("Economy")) return 1.0;
        if (travelClass.equalsIgnoreCase("Business")) return 1.5;
        return 2.0;
    }
    public double getBaseFareFromFlight(){ return getBaseFare(); }
}
