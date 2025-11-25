//Owen Enriquez
public class Truck extends Vehicle{
	
	private double loadCap;
	private double towCap;
	
	//default constructor
	public Truck()
	{
		super();
		this.loadCap = 0.0;
		this.towCap = 0.0;
	}
	
	//Paramertierzed constructor
	public Truck(String xManuName, int xCylinders, String xOwnersName, double xLoadCap, double xTowCap)
	{
		super(xManuName, xCylinders, xOwnersName);
	
		this.setLoad(xLoadCap);
		this.setCapacity(xTowCap);
	}
	
	//my getters/ACcessors
	public double getLoad()
	{
		return this.loadCap;
	}
	
	public double getCapacity()
	{
		return this.towCap;
	}
	
	//My mutators
	public void setLoad(double xLoadCap)
	{
		if(xLoadCap > 0)
		{
			this.loadCap = xLoadCap;
		}
		else
			System.out.println("Invalid load capacity, it must be more than 0!");
	}
	
	public void setCapacity(Double xTowCap)
	{
		if(xTowCap > 0)
		{
			this.towCap = xTowCap;
		}
		else
			System.out.println("Invalid towing capacity, it must be more than 0!");
			
	}

	//This will check if the Vehicle class is equals to super.equals and if its true then true for the truck
	public boolean equals(Truck t)
	{
		return super.equals(t)
				&& this.towCap == t.getLoad()
				&& this.loadCap == t.getLoad();
	}
	
	@Override //his will override and will display the vehicle class aswell as this subclass
	public String toString()
	{
		return super.toString() + "\nLoad Capacity: " + loadCap + "\nTow Capacity: " + towCap + "\n";
	}

}
