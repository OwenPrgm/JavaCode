import java.util.Scanner;
//OWEN ENRIQUEZ
public class HW1 {

	public static final int Current = 2025;
	//Made so I can subtract the users age by the number 2025 to get the year they were born
	
	public static void main(String[] args) {
	
		Scanner key = new Scanner(System.in);
		
		System.out.print("Hello User! I will give you a set of questions and answer them to the best of your abilities.\n");

		System.out.print("Press \"Enter\" when you are ready.");
		
		key.nextLine();
		
		System.out.println("What is your first name:");
		
		String FirstName = key.nextLine();
		
		System.out.println("First Name: "+FirstName);
		
		System.out.println("What is your Last name: ");
		
		String LastName = key.nextLine();
		
		System.out.println("Last Name: "+LastName);
		
		System.out.println("What's your age:");
		
		int Age = key.nextInt();
		
		key.nextLine();
		
		System.out.println("Age \"In years\": "+Age);
		
		System.out.println("What's your phone number please enter with no spaces/dashes/parenthesis");
		
		String Phone = key.next();
		
		System.out.println("Phone: "+Phone);
		
		System.out.println("What is your major:");
		
		String Major = key.next();
		
		System.out.println("Major: "+Major);
		
		System.out.println("What year are you: Freshmen, Sophomore, Junior, Senior");
		
		String Grade = key.next();
		
		System.out.println("Your Grade: "+Grade);
	
		key.nextLine();
		
		System.out.println("What is todays date, when entering do as follows \"mm/dd/yyyy\" please");
		
		String Date = key.nextLine();

		System.out.println("Date: "+Date);
		
		System.out.println("What is your favorite Activity to do");
		
		String Activity = key.next();
		
		System.out.println("Favorite Activity: "+Activity);
		
		System.out.println("What is your favorite food:");
		
		String Food = key.next();
		
		System.out.println("Favorite Food: "+Food);
		
		System.out.println("What is your Car");
		
		String Car = key.next();
		
		System.out.println("Car: "+Car);
		
		System.out.println("OK, now with all of these awnsers I will compile a short Intro for you.");
		
		System.out.println("Press enter to get results!");
		
		//Used Key.nextLine(); x2 so that when they press enter it will then show the results so that the user has time to read the dialog above this note
		key.nextLine();
		key.nextLine();
		
		System.out.println("Here's an quick intro for "+FirstName+" "+LastName);
		
		System.out.println();
		
		//I realized I had to have int for Born,Current,Age otherwise the computer could not calculate the Current - Age because of the difference in primitive types.
		//This part took me quite some time to figure out unfortunately. 
		int Born = Current - Age;
	
		
		
		System.out.println("     You were born in the year "+Born+". You're favorite");
		
		System.out.println("activity is "+Activity+" and your favorite food is "+Food+".");
		
		System.out.println("Your car is a "+Car+". You are a "+Grade+" at USC and your major");
		
		String AreaCode = Phone.substring(0,3);
		String Threediget = Phone.substring(3,6);
		String Fourdiget = Phone.substring(6);
		// 8435437868(Random number)
		// 0123456789			 
		//I used this to tell how to number the substrings so that it reads the number out correctly.
		
		System.out.println("is "+Major+". Your Contact number is ("+AreaCode+")"+Threediget+"-"+Fourdiget+" .You are now");
		
		System.out.println("Offically a Gamecock!");
		
		System.out.println();
		
		String Month = Date.substring(0,2);
		String Day = Date.substring(3,5);
		String Year = Date.substring(6);
		
		// 09/08/2005
		// 012345678910
		// same method I used in the previous block of code ^
		
		System.out.println("Last Updated: "+Month+"."+Day+"."+Year+"");
		//I put "." in between each substring variable so that it will print out as 09.08.2025(example)
				
		
	}

}
