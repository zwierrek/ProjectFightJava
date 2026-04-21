public class Airplane {
    private String Model;
    private String number;
    private int Capacity;
    private int range;

    public Airplane() {
        this.Model = Model;
        this.number = number;
        this.Capacity = Capacity;
        this.range = range;

    }
    public Airplane(String Model, String number, int Capacity, int range) {
        this.Model = " ";
        this.number = number;
        this.Capacity = Capacity;
        this.range = range;
    }

    public String getModel() {
        return Model;
    }

    public void setModel(String model) {
        Model = model;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public double getCapacity() {
        return Capacity;
    }

    public void setCapacity(int Capacity) {
        this.Capacity = Capacity;
    }

    public int getRange() {
        return range;
    }

    public void setRange(int range) {
        this.range = range;
    }

}
