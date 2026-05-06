package dealership.domain;

public class Car {
    private final String id;
    private final String manufacturer;
    private final String model;
    private final int year;
    private VehicleStatus status;

    public Car(String id, String manufacturer, String model, int year){
        this.id = id;
        this.manufacturer = manufacturer;
        this.model = model;
        this.year = year;
        this.status = VehicleStatus.AVAILABLE;
    }

    public void reserve() {
        if (status != VehicleStatus.AVAILABLE) {
            throw new IllegalStateException(
                    "Cannot reserve car with status " + status
            );
        }
        status = VehicleStatus.RESERVED;
    }

    public void sell() {
        if (status != VehicleStatus.RESERVED) {
            throw new IllegalStateException(
                    "Cannot sell car with status " + status
            );
        }
        status = VehicleStatus.SOLD;
    }


    public int getYear() {
        return year;
    }
    public String getId(){
        return id;
    }
    public String getManufacturer(){
        return manufacturer;
    }
    public VehicleStatus getStatus() { return status; }
    public String getModel(){
        return model;
    }
    @Override
    public String toString(){
        return "Car{" +
                "id='" + id + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", status=" + status +
                '}';
    }
}
