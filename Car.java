//Owen enriquez
public class Car extends Vehicle{

	private double mileage;
	private int passengers;
	
	public Car()
	{
		super();
		this.mileage = 0.0;
		this.passengers = 0;
	}
	
	//Here is my Paramerterized Constructor
	public Car(String manuName, int xCylinders, String ownersName, double mileage, int passengers)
	{
		super( manuName, xCylinders, ownersName);
		this.setMileage(mileage);
		this.setPassengers(passengers);
	}
	
	//My Accessors
	public double getMileage()
	{
		return this.mileage;
	}
	
	public int getPassenegers()
	{
		return this.passengers;
	}
	
	//My mutators for Mileage and Passengers
	public void setMileage(double xMileage)
	{
		if(xMileage > 0)
		{
			this.mileage = xMileage;
		}
		else
			System.out.println("Invalid number, mileage must be more than 0");
	}
	
	public void setPassengers(int xPassenger)
	{
		if(xPassenger > 0)
		{
			this.passengers = xPassenger;
		}
		else
			System.out.println("Invalid amount of passengers, must be more than 0.");
	}
	
	
	@Override // This will overide and will display the vehicle class aswell as this subclass
	public String toString()
	{
		return super.toString() + "\nMileage: " +mileage+ "gallons \nNumber of Passengers: " + passengers +"\n";
	}
}
