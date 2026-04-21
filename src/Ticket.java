import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Ticket {
    private int TicketNumber;
    private String PassengerName;
    private String PassengerSurname;
    private String FlightNumber;
    private String GateNumber;
    private String Departure_Airport;
    private String Arrival_Airport;
    private double Price;
    private String Class;

    public Ticket(int TicketNumber, String PassengerName, String PassengerSurname, String FlightNumber, String GateNumber, String Departure_Airport, String Arrival_Airport, String Class, double Price) {
        this.TicketNumber = TicketNumber;
        this.PassengerName = PassengerName;
        this.PassengerSurname = PassengerSurname;
        this.FlightNumber = FlightNumber;
        this.GateNumber = GateNumber;
        this.Departure_Airport = Departure_Airport;
        this.Arrival_Airport = Arrival_Airport;
        this.Class = Class;
        this.Price  = Price;


    }
    public static ArrayList<Ticket> loadTickets() {
        ArrayList<Ticket> Tickets = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("D:\\Pulpit\\Project2\\tickets.csv"));
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String data[] = line.split(",");
                Ticket ti = new Ticket(
                        Integer.parseInt(data[0]),
                        data[1],
                        data[2],
                        data[3],
                        data[4],
                        data[5],
                        data[6],
                        data[7],
                        Double.parseDouble(data[8])
                );
                Tickets.add(ti);
            }
            br.close();
        }catch (Exception e){
            System.out.println("Blad wczytywania T: " + e.getMessage());
        }
        return Tickets;
    }

    public int getTicketNumber() {
        return TicketNumber;
    }

    public void setTicketNumber(int ticketNumber) {
        TicketNumber = ticketNumber;
    }

    public String getPassengerName() {
        return PassengerName;
    }

    public void setPassengerName(String passengerName) {
        PassengerName = passengerName;
    }

    public String getPassengerSurname() {
        return PassengerSurname;
    }

    public void setPassengerSurname(String passengerSurname) {
        PassengerSurname = passengerSurname;
    }

    public String getFlightNumber() {
        return FlightNumber;
    }

    public void setFlightNumber (String flightNumber) {
        FlightNumber = flightNumber;
    }

    public String getGateNumber() {
        return GateNumber;
    }

    public void setGateNumber(String gateNumber) {
        GateNumber = gateNumber;
    }

    public String getDeparture_Airport() {
        return Departure_Airport;
    }

    public void setDeparture_Airport(String departure_Airport) {
        Departure_Airport = departure_Airport;
    }

    public String getArrival_Airport() {
        return Arrival_Airport;
    }

    public void setArrival_Airport(String arrival_Airport) {
        Arrival_Airport = arrival_Airport;
    }

    public void PrintTicket() {
        System.out.println("Ticket Number: " + this.TicketNumber);
        System.out.println("Passenger Name: " + this.PassengerName);
        System.out.println("Passenger Surname: " + this.PassengerSurname);
        System.out.println("Flight Number: " + this.FlightNumber);
        System.out.println("Gate Number: " + this.GateNumber);
        System.out.println("Departure Airport: " + this.Departure_Airport);
        System.out.println("Arrival Airport: " + this.Arrival_Airport);
    }

}
