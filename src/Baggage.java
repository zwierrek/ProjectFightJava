public class Baggage {
    private int BaggageNumber;
    private int Weight;
    private String TagNumber;
    private Passenger passenger;
    private Flight flight;
    private String CarryOnOrChecked;

    public Baggage() {
        this.BaggageNumber = BaggageNumber;
        this.Weight = Weight;
        this.TagNumber = TagNumber;
        this.CarryOnOrChecked = CarryOnOrChecked;
    }

    public Baggage(int BaggageNumber, int Weight, String TagNumber, String CarryOnOrChecked) {
        this.BaggageNumber = BaggageNumber;
        this.Weight = Weight;
        this.TagNumber = TagNumber;
        this.CarryOnOrChecked = CarryOnOrChecked;
    }

    public int getBaggageNumber() {
        return BaggageNumber;
    }

    public void setBaggageNumber(int baggageNumber) {
        BaggageNumber = baggageNumber;
    }

    public int getWeight() {
        return Weight;
    }

    public void setWeight(int weight) {
        Weight = weight;
    }

    public String getTagNumber() {
        return TagNumber;
    }

    public void setTagNumber(String tagNumber) {
        TagNumber = tagNumber;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public void setPassenger(Passenger passenger) {
        this.passenger = passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public void setFlight(Flight flight) {
        this.flight = flight;
    }

    public void setCarryOnOrChecked(String carryOnOrChecked) {
        CarryOnOrChecked = carryOnOrChecked;
    }

    public String getCarryOnOrChecked() {
        return CarryOnOrChecked;
    }

    public void PrintBaggage() {
        System.out.println("Baggage Number: " + BaggageNumber);
        System.out.println("Weight: " + Weight);
        System.out.println("Tag Number: " + TagNumber);
    }

}
