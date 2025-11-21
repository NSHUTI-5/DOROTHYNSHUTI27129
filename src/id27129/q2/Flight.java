package id27129.q2;

public class Flight extends Airline {
    private String flightNumber;
    private String departure;
    private String destination;
    private double baseFare;
    public Flight(int id, String airportName, String airportCode, String airlineName, String airlineCode,
                  String flightNumber, String departure, String destination, double baseFare) {
        super(id, airportName, airportCode, airlineName, airlineCode);
        if (baseFare <= 0) throw new IllegalArgumentException("fare>0");
        this.flightNumber = flightNumber; this.departure = departure; this.destination = destination; this.baseFare = baseFare;
    }
    public double getBaseFare(){return baseFare;}
    public String getFlightNumber(){return flightNumber;}
}
