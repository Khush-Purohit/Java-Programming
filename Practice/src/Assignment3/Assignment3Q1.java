package Assignment3;

public class Assignment3Q1 {
    public static void main(String[] args){
        //Vehicle[] vArr = new Vehicle[4]; 
        Admin admin = new Admin(4);
        vehicle v1 = new FourWheeler("MH12AB1234", "Toyota", "Camry", 3000000);
        vehicle v2 = new FourWheeler("MH10CD1234", "Audi", "Q8", 30000000);
        vehicle v3 = new TwoWheeler("RJ19CD8787", "Suzuki", "Hayabusa", 5000000);
        vehicle v4 = new TwoWheeler("MH14EF1234", "Yamaha", "R15", 1500000);

        

        admin.v[0] = v1;
        admin.v[1] = v2;
        admin.v[2] = v3;
        admin.v[3] = v4;

        admin.generateReport();
    }
}
