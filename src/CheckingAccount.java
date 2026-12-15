import java.util.Arrays;

public class CheckingAccount extends BankAccount {
	protected double interestRate;
	protected double overdraftFee = 30.00;
	
	
	public CheckingAccount (String firstName, String lastName, int accountID, double interestRate) {
		super(firstName, lastName, accountID);
		super.balance = 0.00;
		this.interestRate = interestRate; 
	}
	
    public String processWithdrawal (double moneyOut) {
        try {
        	balance = balance - moneyOut;
        	
            if (balance >= 0) {
            	return "You have withdraw: $" + moneyOut + ". \nYour new balance is: $" + balance;
            }
            else {
            	balance = balance - overdraftFee;
            	return "You have withdraw: $" + moneyOut + ". You have incurred an overdraft fee of $" + overdraftFee + ". \nYour new balance with the fee is: $" + balance;
            }
        } catch (Exception e) {
            return "ERROR Withdrawal Failed: " + e.getMessage();
        }
    }
	
	public void displayAccount() {
        if (accountID != 0) {
            System.out.println("First name: " + firstName);
            System.out.println("Last name: " + lastName);
            System.out.println("Account ID: " + accountID);
            System.out.println("Account Balance: $" + balance);
            System.out.println("Interest Rate" + interestRate);
        } else {
            System.out.println("ACCOUNT DOES NOT EXIST");;
        }
		
	}
	
}
