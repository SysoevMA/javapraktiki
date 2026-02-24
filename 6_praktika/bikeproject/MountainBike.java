package bikeproject;

public class MountainBike extends Bike implements MountainParts, BikeCount {
    private String suspension;
    private String type;
    private int frameSize;
    private int Mcount;

    public MountainBike() {
        this("Bull Horn", "Hardtail", "Maxxis", "dropper", 27, "RockShox XC32", "Pro", 19, 100);
    }

    public MountainBike(String handleBars, String frame, String tyres, String seatType, int numGears, String suspension, String type, int frameSize, int Mcount) {
        super(handleBars, frame, tyres, seatType, numGears);
        this.suspension = suspension;
        this.type = type;
        this.frameSize = frameSize;
        this.Mcount = Mcount;
    }

    public void setBikeCount(int newValue) {
        this.Mcount = newValue;
    }

    public int getBikeCount() {
        return this.Mcount;
    }

    public void setSuspension(String newValue) {
        this.suspension = newValue;
    }

    public String getSuspension() {
        return this.suspension;
    }

    public void setType(String newValue) {
        this.type = newValue;
    }

    public String getType() {
        return this.type;
    }

    public void printDescription() {
        super.printDescription();
        System.out.println("This mountain bike is a " + this.type + " bike and has a " + this.suspension + " suspension and a frame size of " + this.frameSize + " inches. Amount: " + this.Mcount);
    }
}