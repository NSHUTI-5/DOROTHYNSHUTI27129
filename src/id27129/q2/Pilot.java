package id27129.q2;

public class Pilot extends Flight {
    private String pilotName;
    private String licenseNumber;
    private int experienceYears;
    public Pilot(int id, String airportName, String airportCode, String airlineName, String airlineCode,
                 String flightNumber, String departure, String destination, double baseFare,
                 String pilotName, String licenseNumber, int experienceYears) {
        super(id, airportName, airportCode, airlineName, airlineCode, flightNumber, departure, destination, baseFare);
        if (licenseNumber == null || licenseNumber.isEmpty()) throw new IllegalArgumentException("license required");
        if (experienceYears < 2) throw new IllegalArgumentException("experience >=2");
        this.pilotName = pilotName; this.licenseNumber = licenseNumber; this.experienceYears = experienceYears;
    }
}

