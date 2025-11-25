//Owen Enriquez
//This is my Base Class
public class Vehicle {

	private String manuName;
	private int cylinders;
	private String ownersName;

	//Default Construct
	public Vehicle()
	{
		this.manuName = "Unknown";
		this.cylinders = 1;
		this.ownersName = "Unkown";
	}
	
	//Peramerterzied constructor
	public Vehicle(String xManuName, int xCylinders , String xOwnersName)
	{
		this.setManufactureName(xManuName);
		this.setCylinders(xCylinders);	
		this.setOwnersName(xOwnersName);
	}
		
	//these are my getters/ Accessors
	public String getManufactureName()
	{
		return this.manuName;
	}
	
	public int getCylinders()
	{
		return this.cylinders;
	}
	
	public String getOwnersName()
	{
		return this.ownersName;
	}
	
	//These are my mutators
	public void setManufactureName(String xManuName)
	{
		if(xManuName != null || !xManuName.isEmpty())
		{
			this.manuName = xManuName; 
		}
	}
	
	public void setCylinders(int xCylinders)
	{
		if(xCylinders > 0)
		{
			this.cylinders = xCylinders;
		}
	}
	
	public void setOwnersName(String xOwnersName)
	{
		if(xOwnersName != null || !xOwnersName.isEmpty())
		{
			this.ownersName = xOwnersName;
		}
	}
	
	//THis will check if the values are equal
	public boolean equals(Vehicle v)
	{
			return this.manuName.equalsIgnoreCase(v.getManufactureName())
					&&
					this.cylinders == v.getCylinders()
					&&
					this.ownersName.equalsIgnoreCase(v.getOwnersName());
	}
	
	
	public String toString()
	{
		return "Manufacturer: " + manuName + "\n" +
				"Number of Cylinders: "+ cylinders + "\n" +
				"Owner: " + ownersName;
				
	}

}
