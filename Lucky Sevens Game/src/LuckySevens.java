import java.util.Scanner;

public class LuckySevens
	{

		public static void main(String[] args)
			{
				System.out.println("Do you want to play?");
				System.out.println("1. Yes");
				System.out.println("2. No");
				Scanner play = new Scanner(System.in);
				int playerWantsToPlay = play.nextInt();
				
				int money = 100;
				
				while (money > 0 && playerWantsToPlay == 1) {
					
				int dice1 = (int)(Math.random()*7);
				System.out.println(dice1);
				int dice2 = (int)(Math.random()*7);
				System.out.println(dice2);
				
				if (dice1 + dice2 < 7) {
					int i = 10;
					 money = money - i;
					 System.out.println(money);
				}
				
				else if (dice1 + dice2 > 7) {
					int i = 10;
					 money = money - i; 
					 System.out.println(money);
				}
				
				else if (dice1 + dice2 == 7) {
					int i = 10;
					money = money + i;
					System.out.println(money);
				}
				}

			}

	}
