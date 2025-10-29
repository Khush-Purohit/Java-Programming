package Assignment3;

public abstract class vehicle {
	
		String RegNo;
		String make;
		String model;
		double price;
		
		
		public vehicle(String registrationNo,String make2,String model,double price)
		{
			this.RegNo = registrationNo;
			this.make = make2;
			this.model = model;
			this.price = price;
		}
		
		public abstract double calculateInsurance();
		
		public void displayDetails() {
	        System.out.println("Registration No: " + RegNo);
	        System.out.println("Make: " + make);
	        System.out.println("Model: " + model);
	        System.out.println("Price: ₹" + price);
	        System.out.printf("Insurance Amount: ₹%.2f\n", calculateInsurance());
	        System.out.println("---------------------------");
	    }
		
}
