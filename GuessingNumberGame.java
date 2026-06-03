import java.util.Scanner;
public class GuessingNumberGame{
	public static void Guessnumber()
	{
		Scanner sc = new Scanner(System.in);
		int number = 1 + (int) (100 * Math.random());

		int G = 7;
		System.out.print("Guess the number between 1 to 100.");
		System.out.println(
			"You have " + G +" number of attempt remaining.");

		for(int i=0; i<G; i++)
		{
			System.out.print("Enter your guess : ");
			int guess = sc.nextInt();


		if (guess==number){
			System.out.println(
			"Congratulation you guess the correct number.");
		return;
		}
		else if (guess<number){
			System.out.println(
				"The number is greaterthan " +guess);
		}
		else{
			System.out.println(
				"The number is lessthan " + guess);
		}
		}
		System.out.println("You have exhausted all attempt. The correct number is " +number);
	}
	public static void main(String args [])
	{
		Guessnumber();
	}
}