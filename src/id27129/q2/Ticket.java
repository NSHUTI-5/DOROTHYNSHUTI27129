package id27129.q2;

import java.util.Scanner;

public final class Ticket extends Payment {
    private String ticketNumber;
    public Ticket(int id, String airportName, String airportCode, String airlineName, String airlineCode,
                  String flightNumber, String departure, String destination, double baseFare,
                  String pilotName, String licenseNumber, int experienceYears,
                  String crewName, String role, String shift,
                  String passengerName, int age,
                  String bookingDate, String seatNumber, String travelClass,
                  String paymentDate, String paymentMethod, double amountPaid,
                  String ticketNumber) {
        super(id, airportName, airportCode, airlineName, airlineCode, flightNumber, departure, destination, baseFare,
                pilotName, licenseNumber, experienceYears, crewName, role, shift, passengerName, age, bookingDate, seatNumber, travelClass, paymentDate, paymentMethod, amountPaid);
        this.ticketNumber = ticketNumber;
    }

    public double calculateFare() {
        double base = getBaseFareFromFlight();
        double tax = 0.10 * base;
        return base + tax;
    }

    public void printTicket() {
        System.out.println("=== Ticket 27129 ===");
        System.out.println("Ticket No: " + ticketNumber + " 27129");
        System.out.println("Passenger: " + getPassengerName() + " 27129");
        System.out.println("Flight: " + getFlightNumber() + " 27129");
        System.out.printf("Fare: %.2f 27129%n", calculateFare());
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Passenger name: ");
            String pn = sc.nextLine();
            System.out.print("Age: ");
            int age = Integer.parseInt(sc.nextLine());
            System.out.print("Flight number: ");
            String fn = sc.nextLine();
            System.out.print("Base fare: ");
            double base = Double.parseDouble(sc.nextLine());
            System.out.print("Travel class (Economy/Business/First): ");
            String cls = sc.nextLine();
            System.out.print("Seat number: ");
            String seat = sc.nextLine();
            System.out.print("Payment amount: ");
            double paid = Double.parseDouble(sc.nextLine());
            Ticket t = new Ticket(1, "AirportA", "AAA", "AirCo", "AC", fn, "AAA", "BBB", base,
                    "PilotX", "LIC01", 5, "CrewA", "Lead", "Day",
                    pn, age, "2025-11-19", seat, cls,
                    "2025-11-19", "Card", paid, "TKT-001");
            t.printTicket();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage() + " 27129");
        } finally {
            sc.close();
        }
    }
}

