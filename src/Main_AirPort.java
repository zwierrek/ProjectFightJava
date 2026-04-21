import java.util.ArrayList;
import java.util.Scanner;

public class Main_AirPort {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Wczytaj loty z bazy
        ArrayList<Flight> flights = Flight.loadFlights();
        System.out.println("Wczytano lotow: " + flights.size());
        // Przykladowy samolot
        //Airplane airplane1 = new Airplane("Boeing 747", "11-0876", 100, 2000);
        // Przypisz samolot do pierwszego lotu
        //flights.get(0).setAirplane(airplane1);
        // Wyswietl info o pierwszym locie
        //flights.get(0).GetFlightInfo();
        // Start menu
        start_simulation(scanner);
    }

    public static void start_simulation(Scanner scanner) {
        System.out.println("WCZYTYWANIE PLIKÓW: ");
        ArrayList<Passenger> pass = Passenger.loadPassenegrs();
        ArrayList<Ticket> tickets = Ticket.loadTickets();
        ArrayList<Flight> flights = Flight.loadFlights();
        System.out.println("Pliki wczytane!");
        System.out.println("\nWitaj w systemie lotniska!");
        System.out.println("1) Wyswietl informacje o locie");
        System.out.println("2) Zrób Check-in na lot");
        System.out.println("3) Sprawdz informacje na temat swojego lotu");
        System.out.println("4) Sparawdź informacje na temat bagazu");
        System.out.println("5) Przeczytaj Informacje o Lotnisku");
        System.out.println("6) Sprawdz popularne destynacje");
        System.out.println("7) Sprawdz ważność swojego biletu");
        System.out.println("8) Kontrola Bezpieczenstwa (Czy osba przeszła)");

        System.out.println("0) Wyjdz");
        System.out.print("Wybierz opcje: ");

        int choice = scanner.nextInt();
        while (choice != 0) {
            if (choice == 1) {
                System.out.print("Podaj numer lotu (np. SG-8709): ");
                String flightNum = scanner.next();
                boolean found = false;
                for (Flight f : flights) {
                    if (f.getFlightNumber().equals(flightNum)) {
                        f.GetFlightInfo();
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    System.out.println("Nie znaleziono lotu: " + flightNum);
                }
            }
            if (choice == 2) {
                System.out.println("Podaj nazwisko Pasażera: ");
                String Surname = scanner.next();
                boolean found = false;
                for (Passenger p : pass) {
                    if (p.getSurname().equals(Surname)) {
                        for (Flight f : flights) {
                            if (f.getFlightNumber().equals(p.getFlightNumber())){
                                System.out.println("Zostałeś odprawiony!"+"\n"+f.getAirline() +"Życzy Miłej Podrózy!");
                                f.GetFlightInfo();
                                Passenger.CheckIn();
                            }
                        }
                    }else{
                        System.out.println("Nie znaleziono Pasażera");
                    }
                }
            }
            if (choice == 3){
                System.out.println("Podaj numer biletu: ");
                int numer = scanner.nextInt();
                for(Ticket t : tickets){
                    if(numer == t.getTicketNumber()){
                        System.out.println();
                    }
                }

            }
            if (choice ==4 ){


            }
            if (choice == 5){

            }
            if (choice == 6){

            }
            if (choice == 7){

            }
            System.out.println("1) Wyswietl informacje o locie");
            System.out.println("2) Wyjdz");
            System.out.print("Wybierz opcje: ");
            choice = scanner.nextInt();
        }
        System.out.println("Do zobaczenia!");
        scanner.close();
        System.exit(0);
    }
}