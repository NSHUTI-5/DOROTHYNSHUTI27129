package id27129.q2;

public class Airline extends Airport {
    private String airlineName;
    private String airlineCode; // 2-4 letters
    public Airline(int id, String airportName, String airportCode, String airlineName, String airlineCode) {
        super(id, airportName, airportCode);
        if (airlineCode == null || airlineCode.length() < 2 || airlineCode.length() > 4)
            throw new IllegalArgumentException("airlineCode 2-4 letters");
        this.airlineName = airlineName; this.airlineCode = airlineCode;
    }
    public String getAirlineName(){return airlineName;}
}
