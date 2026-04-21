import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Flight{

    // Z bazy danych CSV
    private String FlightNumber;       // data[2] - np. "SG-8709"
    private String Airline;            // data[1] - np. "SpiceJet"
    private String Departure_Airport;  // data[3] - source_city
    private String DepartureTime;      // data[4] - departure_time
    private String Stops;              // data[5] - stops
    private String ArrivalTime;        // data[6] - arrival_time
    private String Arrival_Airport;    // data[7] - destination_city
    private String TicketClass;        // data[8] - class (Economy/Business)
    private double Duration;           // data[9] - duration
    private int DaysLeft;              // data[10] - days_left
    private int Price;                 // data[11] - price

    // Dodane własne pola (nie ma w CSV)
    private String Status;             // np. "Scheduled", "Delayed", "Cancelled"
    private String Gate;               // np. "A12"
    private String Terminal;           // np. "Terminal 1"
    private Airplane airplane;
    private ArrayList<Passenger> passengersList = new ArrayList<>();

    // Konstruktor do wczytywania z CSV
    public Flight(String flightNumber, String airline, String sourceCity,
                   String departureTime, String stops, String arrivalTime,
                   String destinationCity, String ticketClass,
                   double duration, int daysLeft, int price) {
        this.FlightNumber = flightNumber;
        this.Airline = airline;
        this.Departure_Airport = sourceCity;
        this.DepartureTime = departureTime;
        this.Stops = stops;
        this.ArrivalTime = arrivalTime;
        this.Arrival_Airport = destinationCity;
        this.TicketClass = ticketClass;
        this.Duration = duration;
        this.DaysLeft = daysLeft;
        this.Price = price;
        // wartosci domyslne dla pol spoza CSV
        this.Status = "Scheduled";
        this.Gate = "TBD";
        this.Terminal = "Terminal 1";
        this.passengersList = new ArrayList<>();
    }

    // Gettery i settery
    public String getFlightNumber() { return FlightNumber; }
    public void setFlightNumber(String flightNumber) { FlightNumber = flightNumber; }

    public String getAirline() { return Airline; }
    public void setAirline(String airline) { Airline = airline; }

    public String getDeparture_Airport() { return Departure_Airport; }
    public void setDeparture_Airport(String departure_Airport) { Departure_Airport = departure_Airport; }

    public String getDepartureTime() { return DepartureTime; }
    public void setDepartureTime(String departureTime) { DepartureTime = departureTime; }

    public String getStops() { return Stops; }
    public void setStops(String stops) { Stops = stops; }

    public String getArrivalTime() { return ArrivalTime; }
    public void setArrivalTime(String arrivalTime) { ArrivalTime = arrivalTime; }

    public String getArrival_Airport() { return Arrival_Airport; }
    public void setArrival_Airport(String arrival_Airport) { Arrival_Airport = arrival_Airport; }

    public String getTicketClass() { return TicketClass; }
    public void setTicketClass(String ticketClass) { TicketClass = ticketClass; }

    public double getDuration() { return Duration; }
    public void setDuration(double duration) { Duration = duration; }

    public int getDaysLeft() { return DaysLeft; }
    public void setDaysLeft(int daysLeft) { DaysLeft = daysLeft; }

    public int getPrice() { return Price; }
    public void setPrice(int price) { Price = price; }

    public String getStatus() { return Status; }
    public void setStatus(String status) { Status = status; }

    public String getGate() { return Gate; }
    public void setGate(String gate) { Gate = gate; }

    public String getTerminal() { return Terminal; }
    public void setTerminal(String terminal) { Terminal = terminal; }

    public Airplane getAirplane() { return airplane; }
    public void setAirplane(Airplane airplane) { this.airplane = airplane; }

    public ArrayList<Passenger> getPassengersList() { return passengersList; }

    // Logika biznesowa
    public void AddPassenger(Passenger passenger) {
        if (airplane == null) {
            System.out.println("Brak przypisanego samolotu!");
            return;
        }
        if (passengersList.size() < airplane.getCapacity()) {
            passengersList.add(passenger);
            System.out.println("Pasazer " + passenger.getName() + " dodany do lotu " + FlightNumber);
        } else {
            System.out.println("Samolot pelny! Nie mozna dodac pasazera.");
        }
    }

    public void RemovePassenger(Passenger passenger) {
        passengersList.remove(passenger);
    }

    public void PrintPassengers() {
        for (Passenger p : passengersList) {
            System.out.println(p.getName() + " " + p.getSurname() + " | Lot: " + FlightNumber);
        }
    }

    public void GetFlightInfo() {
        System.out.println("=== Informacje o locie ===");
        System.out.println("Numer lotu:    " + FlightNumber);
        System.out.println("Linia:         " + Airline);
        System.out.println("Skad:          " + Departure_Airport + " (" + DepartureTime + ")");
        System.out.println("Dokad:         " + Arrival_Airport + " (" + ArrivalTime + ")");
        System.out.println("Czas lotu:     " + Duration + "h");
        System.out.println("Przystanki:    " + Stops);
        System.out.println("Klasa:         " + TicketClass);
        System.out.println("Cena:          " + Price + " INR");
        System.out.println("Dni do lotu:   " + DaysLeft);
        System.out.println("Status:        " + Status);
        System.out.println("Bramka:        " + Gate);
        System.out.println("Terminal:      " + Terminal);
        System.out.println("Pasazerowie:   " + passengersList.size());
    }
    public static ArrayList<Flight> loadFlights() {
        ArrayList<Flight> flights = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("D:\\Pulpit\\Project\\airlines_flights_data.csv")
            );
            String line;
            br.readLine(); // pomija naglowek
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                Flight f = new Flight(
                        data[2],                        // flight number
                        data[1],                        // airline
                        data[3],                        // source_city
                        data[4],                        // departure_time
                        data[5],                        // stops
                        data[6],                        // arrival_time
                        data[7],                        // destination_city
                        data[8],                        // class
                        Double.parseDouble(data[9]),    // duration
                        Integer.parseInt(data[10]),     // days_left
                        Integer.parseInt(data[11])      // price
                );
                flights.add(f);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Blad wczytywania Samolot: " + e.getMessage());
        }
        return flights;
    }

}