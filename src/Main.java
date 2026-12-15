public class Main {
	public static void main(String[] args) {


		System.out.println("*************** BANKACCOUNT (SUPERCLASS) TESTS ***************");
		BankAccount myBalanceSuper = new BankAccount("Jane", "Doe", 64091265);

		System.out.println("\n-- Summary --");
		myBalanceSuper.accountSummary();


		System.out.println("\n-- Setters --");
		myBalanceSuper.setFirstName("John");
		myBalanceSuper.setLastName("Doe");
		myBalanceSuper.setAccountID(64521265);
		myBalanceSuper.deposit(520.00);
		myBalanceSuper.deposit(50.00);
		myBalanceSuper.deposit(-50.00);
		myBalanceSuper.withdrawal(20.00);

		System.out.println("\n-- Getters --");
		System.out.println("First Name: " + myBalanceSuper.getFirstName());
		System.out.println("Last Name: " + myBalanceSuper.getLastName());
		System.out.println("Account ID: " + myBalanceSuper.getAccountID());
		System.out.println("Balance: $" + myBalanceSuper.getBalance());

		System.out.println("\n-- Summary --");
		myBalanceSuper.accountSummary();
		
		System.out.println("\n");

		System.out.println("\n*************** CHECKINGACCOUNT (SUBCLASS) TEST 1: OVERDRAFT ***************");
		CheckingAccount myBalanceSub = new CheckingAccount("John", "Doe", 987654321, 0.12);

		System.out.println("\n-- Summary --");
		myBalanceSub.accountSummary();
		myBalanceSub.displayAccount();

		System.out.println("\n-- Setters --");
		myBalanceSub.setFirstName("Jane");
		myBalanceSub.setLastName("Dough");
		myBalanceSub.setAccountID(123456789);
		myBalanceSub.deposit(12.00);
		myBalanceSub.processWithdrawal(200.00);
		myBalanceSub.deposit(520.00);

		System.out.println("\n-- Getters --");
		System.out.println("First Name: " + myBalanceSub.getFirstName());
		System.out.println("Last Name: " + myBalanceSub.getLastName());
		System.out.println("Account ID: " + myBalanceSub.getAccountID());
		System.out.println("Balance: $" + myBalanceSub.getBalance());

		System.out.println("\n-- Summary --");
		myBalanceSub.accountSummary();
		myBalanceSub.displayAccount();

		System.out.println("\n");

		System.out.println("\n*************** CHECKINGACCOUNT (SUBCLASS) TEST 2: NO OVERDRAFT ***************");
		CheckingAccount myBalanceSubTwo = new CheckingAccount("Jennifer", "Halls", 515486185, 0.80);

		System.out.println("\n-- Summary --");
		myBalanceSubTwo.accountSummary();
		myBalanceSubTwo.displayAccount();

		System.out.println("\n-- Setters --");
		myBalanceSubTwo.setFirstName("Jenny");
		myBalanceSubTwo.setLastName("McGonigle");
		myBalanceSubTwo.setAccountID(523486155);
		myBalanceSubTwo.deposit(333.00);
		myBalanceSubTwo.processWithdrawal(20.00);
		myBalanceSubTwo.deposit(46.00);

		System.out.println("\n-- Getters --");
		System.out.println("First Name: " + myBalanceSubTwo.getFirstName());
		System.out.println("Last Name: " + myBalanceSubTwo.getLastName());
		System.out.println("Account ID: " + myBalanceSubTwo.getAccountID());
		System.out.println("Balance: $" + myBalanceSubTwo.getBalance());

		System.out.println("\n-- Summary --");
		myBalanceSubTwo.accountSummary();
		myBalanceSubTwo.displayAccount();

	}
}



///*
//Getters should return real values, not formatted text. For example, getBalance shouldn't return "Account Balance: $160.0".
//getBalance should return a double
//getAccountID should return an int
//The name getters should return plain strings
//accountSummary should print directly. Right now it returns an array that Main has to print.
//Take the dollar sign off the interest rate. It currently shows "$12.0%".
//Fix setAccontID:
//Rename it to setAccountID
//Its check looks at the new ID instead of the existing account. Make it match the check in your other setters.
//Remove the try/catch blocks around simple math, since that math can't throw an exception. Validate input instead, such as rejecting negative deposits.
//Remove the unused Arrays import from both account classes.
//Add a screenshot of your Git repository. Right now there's only a link.
//Add at least one more test-case screenshot. You currently show the same test twice. A withdrawal that leaves the balance positive would work.
//Fix the typos "withdrawm" and "DOE NOT EXIST."
// */