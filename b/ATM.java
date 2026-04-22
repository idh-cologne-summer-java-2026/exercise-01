package b;

import java.io.*;

public class ATM {
	
	int balance = 350;
	/**
	 * Main command loop of the ATM
	 * Asks the user to enter a number, and passes this number to the function cashout(...) 
	 * which actually does the calculation and produces money.
	 * If the user enters anything that cannot be converted to an integer number, the loop breaks 
	 * and the program exists
	 */
	public void run() {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		while(true) {
			try {
				System.out.print("Enter the amount to withdraw: ");
				int amount = Integer.parseInt(br.readLine());
				cashout(amount);
			} catch (NumberFormatException e) {
				System.out.println("Please enter a valid integer number.");
				break;
			} catch (IOException e) {
				System.out.println("An IO Exception has occurred, please refer to our helpline so nothing will be done about this.");
				break;
			}
		}
	}
	
	public void cashout(int amount) {
		if(balance >= amount) {
			balance -= amount;
			System.out.println("Money withdrawn successfully. Current balance: " + balance);
		} else {
			System.out.println("This is more money than you have. Sorry you're broke or whatever ;(");
		};
	};
	
	/**
	 * Launches the ATM
	 */
	public static void main(String[] args) {
		ATM atm = new ATM();
		atm.run();
	};
};