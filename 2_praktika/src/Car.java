public class Car {

    private String model;
    private String license;
    private String color;
    private int year;

    public Car(String model, String license, String color, int year) {
        this.model = model;
        this.license = license;
        this.color = color;
        this.year = year;
    }

    public Car(String model, String color) {
        this.model = model;
        this.license = "empty";
        this.color = color;
        this.year = -1;
    }

    public Car() {
        this.model = "undefined";
        this.license = "empty";
        this.color = "empty";
        this.year = -1;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getModel() {
        return model;
    }

    public void setLicense(String license) {
        this.license = license;
    }

    public String getLicense() {
        return license;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public int getYear() {
        return year;
    }

    public String To_String() {
        return this.model + ' ' + this.license + ' ' + this.color + ' ' + this.year;
    }
}
