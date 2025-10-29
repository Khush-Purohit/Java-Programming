package Assignment3;
public class Admin {
	
	public vehicle[] v;
	public int size;
	
	public Admin(int size){
		this.size=size;
		v=new vehicle[size];
	}
	
	public void displayInsurance(vehicle v) {
		Policy p = new Policy();
		p.displayInsurance(v);
	}

	public void generateReport(){
		for (vehicle v1:v){
			System.out.println(v1.make+ " "+v1.make+" " + v1.calculateInsurance());
		}
	}
}
   