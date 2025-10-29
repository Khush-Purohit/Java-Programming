package Assignment3;

class FourWheeler extends vehicle {
    public FourWheeler(String registrationNo, String make, String model, double price) {
        super(registrationNo, make, model, price);
    }

    @Override
    public double calculateInsurance() {
        return price * 0.10; 
    }
}
