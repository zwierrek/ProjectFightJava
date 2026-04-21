import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Scanner;

public class Main2_AirPort2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Wczytaj loty z bazy
        ArrayList<Flight> flights = loadFlights();
        System.out.println("Wczytano lotow: " + flights.size());

        // Przykladowy samolot
        Airplane airplane1 = new Airplane("Boeing 747", "11-0876", 100, 2000);

        // Przypisz samolot do pierwszego lotu
        flights.get(0).setAirplane(airplane1);

        // Wyswietl info o pierwszym locie
        flights.get(0).GetFlightInfo();

        // Start menu
        start_simulation(scanner, flights);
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
            System.out.println("Blad wczytywania: " + e.getMessage());
        }
        return flights;
    }

    public static void start_simulation(Scanner scanner, ArrayList<Flight> flights) {
        System.out.println("\nWitaj w systemie lotniska!");
        System.out.println("1) Wyswietl informacje o locie");
        System.out.println("2) Wyjdz");
        System.out.print("Wybierz opcje: ");

        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.print("Podaj numer lotu (np. SG-8709): ");
            String flightNum = scanner.next();
            for (Flight f : flights) {
                if (f.getFlightNumber().equals(flightNum)) {
                    f.GetFlightInfo();
                    return;
                }
            }
            System.out.println("Nie znaleziono lotu: " + flightNum);
        }
    }
}