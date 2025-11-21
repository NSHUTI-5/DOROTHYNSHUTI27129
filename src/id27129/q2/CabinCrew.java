package id27129.q2;

public class CabinCrew extends Pilot {
    private String crewName;
    private String role;
    private String shift; // Day/Night
    public CabinCrew(int id, String airportName, String airportCode, String airlineName, String airlineCode,
                     String flightNumber, String departure, String destination, double baseFare,
                     String pilotName, String licenseNumber, int experienceYears,
                     String crewName, String role, String shift) {
        super(id, airportName, airportCode, airlineName, airlineCode, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears);
        if (!"Day".equalsIgnoreCase(shift) && !"Night".equalsIgnoreCase(shift))
            throw new IllegalArgumentException("shift must be Day or Night");
        this.crewName = crewName; this.role = role; this.shift = shift;
    }
}

