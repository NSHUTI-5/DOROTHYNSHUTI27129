package id27129.q2;

public class Payment extends Booking {
    private String paymentDate;
    private String paymentMethod;
    private double amountPaid;
    public Payment(int id, String airportName, String airportCode, String airlineName, String airlineCode,
                   String flightNumber, String departure, String destination, double baseFare,
                   String pilotName, String licenseNumber, int experienceYears,
                   String crewName, String role, String shift,
                   String passengerName, int age,
                   String bookingDate, String seatNumber, String travelClass,
                   String paymentDate, String paymentMethod, double amountPaid) {
        super(id, airportName, airportCode, airlineName, airlineCode, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, bookingDate, seatNumber, travelClass);
        if (amountPaid <= 0) throw new IllegalArgumentException("amount>0");
        this.paymentDate = paymentDate; this.paymentMethod = paymentMethod; this.amountPaid = amountPaid;
    }
    public double getAmountPaid(){return amountPaid;}
}

