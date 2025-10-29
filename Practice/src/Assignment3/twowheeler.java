package Assignment3;

class TwoWheeler extends vehicle {
    public TwoWheeler(String registrationNo, String make2, String model, double price) {
        super(registrationNo, make2, model, price);
    }

    @Override
    public double calculateInsurance() {
        return price * 0.05; 
    }
}
