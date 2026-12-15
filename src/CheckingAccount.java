public class CheckingAccount extends BankAccount {
	protected double interestRate;
	protected double overdraftFee = 30.00;
	
	
	public CheckingAccount (String firstName, String lastName, int accountID, double interestRate) {
		super(firstName, lastName, accountID);
		super.balance = 0.00;
		this.interestRate = interestRate; 
	}
	
    public void processWithdrawal (double moneyOut) {

        if (moneyOut > 0.01) {
            balance = balance - moneyOut;
            if (balance >= 0) {
                System.out.println("You have withdrawn: $" + moneyOut + ". \nYour new balance is: $" + balance);
            }
            else {
                balance = balance - overdraftFee;
                System.out.println("You have withdrawn: $" + moneyOut + ". You have incurred an overdraft fee of $" + overdraftFee + ". \nYour new balance with the fee is: $" + balance);
            }
    } else {
            System.out.println("Cannot withdraw less than 1 cent");
    }
        }

	
	public void displayAccount() {
        if (accountID != 0) {
            System.out.println("First name: " + firstName);
            System.out.println("Last name: " + lastName);
            System.out.println("Account ID: " + accountID);
            System.out.println("Account Balance: $" + balance);
            System.out.println("Interest Rate: " + 100*interestRate + "%");
        } else {
            System.out.println("ACCOUNT DOES NOT EXIST");;
        }
		
	}
	
}
