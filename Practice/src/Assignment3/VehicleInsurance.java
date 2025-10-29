package Assignment3;

public class VehicleInsurance {
    public static void main(String[] args) {
        vehicle bike = new TwoWheeler("MH12AB1234", "Honda", "Activa", 75000);
        vehicle car = new FourWheeler("MH12CD5678", "Maruti", "Swift", 600000);

        bike.displayDetails();
        car.displayDetails();
    }
}
