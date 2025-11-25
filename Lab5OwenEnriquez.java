//Owen Enriquez
import java.util.Scanner;
public class Lab5OwenEnriquez {
	public static void main(String[] args) {
	Scanner key = new Scanner(System.in);

	String response = "";
	
    do 
    {
    	
    	System.out.println("How many dollars would you like to spend on chocolate from the vending machine?");
    	    
    	int dollars = key.nextInt();
    	    
    //If the user enters a negative number it will give them a error message, otherwise it will do the appropriate actions
    if (dollars < 0) 
    {
        System.out.println("Invalid value for amount! Exiting the program!");
    } 
    else 
    {
        int chocolates = dollars; // initial chocolates bought with money
        int coupons = dollars;    // initial coupons earned

        // Keep redeeming while we have at least 6 coupons
        while (coupons >= 6) 
        {
            int extraBars = coupons / 6;   // number of free bars
            chocolates += extraBars;       // made so it adds free bars to total chocolates
            coupons = coupons % 6 + extraBars; // leftover coupons + new coupons from free bars
        }

        System.out.println("You can buy " + chocolates + " chocolate bars and will have " + coupons + " coupons left!");
        System.out.println("Would you like to change the amount of chocolate bars you want to purchase? yes or no");
        
        response= key.next();
    }

	}while(response.equalsIgnoreCase("yes")); //This will allow the program to be reused as many times as you want
    
    System.out.println("Exiting program!");
    
	}
}
