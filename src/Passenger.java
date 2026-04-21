import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class Passenger {
    private String Name;
    private String Surname;
    private int PassportNumber;
    private int SeatNumber;
    private String FlightNumber;
    private static boolean CheckIn = false;
    private Flight flight;

    public Passenger() {
        this.Name = Name;
        this.Surname = Surname;
        this.PassportNumber = PassportNumber;
        this.SeatNumber = SeatNumber;
        this.FlightNumber = FlightNumber;
    }

    public Passenger(String Name, String Surname, int PassportNumber, int SeatNumber, String FlightNumber) {
        this.Name = Name;
        this.Surname = Surname;
        this.PassportNumber = PassportNumber;
        this.SeatNumber = SeatNumber;


    }
    public static ArrayList<Passenger> loadPassenegrs() {
        ArrayList<Passenger> pass = new ArrayList<>();
        try {
            BufferedReader br = new BufferedReader(
                    new FileReader("D:\\Pulpit\\Project\\passengers.csv"));
            String line;
            br.readLine();
            while ((line = br.readLine()) != null) {
                String data[] = line.split(",");
                Passenger p = new Passenger(
                        data[1],
                        data[2],
                        Integer.parseInt(data[0]),
                        Integer.parseInt(data[3]),
                        data[4]);
                pass.add(p);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Blad wczytywania P: " + e.getMessage());
        }
        return pass;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getSurname() {
        return Surname;
    }

    public void setSurname(String surname) {
        Surname = surname;
    }

    public int getPassportNumber() {
        return PassportNumber;
    }

    public void setPassportNumber(int passportNumber) {
        PassportNumber = passportNumber;
    }

    public int getSeatNumber() {
        return SeatNumber;
    }

    public void setSeatNumber(int seatNumber) {
        SeatNumber = seatNumber;
    }

    public String getFlightNumber() {
        return FlightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        FlightNumber = flightNumber;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public static boolean CheckIn() {
         CheckIn = true;
        System.out.println("Zostałeś odprawiony na podróż!");
        return CheckIn;
    }

}
