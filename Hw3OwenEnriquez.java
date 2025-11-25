import java.util.Scanner;
import java.util.Random;
//Owen Enriquez
public class Hw3OwenEnriquez {
	
	public static void main(String[] args) {
		
		Scanner key = new Scanner(System.in);
		Random r = new Random();
		
		boolean Again = true;
		
		while(Again)
		{
			
			System.out.println("Welcome to rock paper scissors");
			int playerscore= 0;
			int computerscore= 0;
			int gamecount= 0;
			//These set the value to 0 so that they can be used to store values that will count up
	
		for(gamecount = 1; gamecount <= 3; gamecount++)
			/*For the first section It is the round count or game count.
			 * - In the second section it will check if game count is less than or equal to 3
			 * 	 if not then it will run the block of code again until it reaches game count 3.
			 * - In the third section after the code is checked and runs It will add 1 to the game count.*/
		{
			System.out.println("\nRound "+gamecount);
			System.out.println("Please enter \"Rock\" \"Paper\" or \"Scissor\". ");
			String PlayerResponse = key.nextLine().toLowerCase();
			//.toLowerCase allows the response to be read no mater if the user types Upper lower case letters
			
		
			int compchoice= r.nextInt(3);
			String RPC = "";
			//This is switch choice for the computer so it will randomly choose a number
			switch(compchoice)
			{
			case 0:
				RPC = "Rock";
				break;
			case 1:
				RPC = "Paper";
				break;
			case 2:
				RPC = "Scissor";
				break;
				
			}
		
			System.out.println("The Computer chose: "+ RPC);
			
			switch(PlayerResponse)
			{
			case "rock":
				if(RPC.equals("paper"))
				{
					System.out.println("The Computer wins this round.");
					computerscore++;
				}
				else if(RPC.equals("Scissor"))
				{
					System.out.println("Player win this round.");
					playerscore++;
				}
				else
				{
					System.out.println("Its a draw!");
				}
				break;
			case "paper":
				if(RPC.equals("paper"))
				{
					System.out.println("It's a draw!");
				}
				else if(RPC.equals("Rock"))
				{
					System.out.println("Player wins this round.");
					playerscore++;
				}
				else
				{
					System.out.println("The Computer wins this round.");
					computerscore++;
				}
				break;
			case "scissor":
				if(RPC.equals("Paper"))
				{
					System.out.println("Player wins this round.");
					playerscore++;
				}
				else if(RPC.equals("Rock"))
				{
					System.out.println("The Computer wins this round.");
					computerscore++;
				}
				else
				{
					System.out.println("It's a draw!");
				}
				break;
				
				default:
					System.out.println("Invalid imput, Computer gets a point!");
					computerscore++;
					break;
			}
			
			System.out.println("Player score: "+playerscore+" | Computer Score: "+ computerscore);
			
		}
		
		System.out.print("\nFinal Results: ");
		if (playerscore > computerscore)
		{
			System.out.println("Congradulations, you Won!");
		}
		else if(playerscore < computerscore)
		{
			System.out.println("The Computer Won!");
		}
		else
		{
			System.out.println("Its a tie!");
		}
		
		System.out.println("Would you like to play again? (Yes or No): ");
		String response = key.nextLine().toLowerCase();
		Again= response.equals("yes");
		//When the user 
	}
		System.out.println("Good game, come back again!");
		System.exit(0);
	}
}
