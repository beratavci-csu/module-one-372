import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
		
		System.out.println("SUPERCLASS");
		BankAccount myBalanceSuper = new BankAccount("Jane", "Doe", 64091265);
		System.out.println(Arrays.toString(myBalanceSuper.accountSummary()));
		System.out.println(myBalanceSuper.setFirstName("John"));
		System.out.println(myBalanceSuper.setLastName("Doe"));
		System.out.println(myBalanceSuper.setAccountID(64521265));
		System.out.println(myBalanceSuper.deposit(520.00));
		System.out.println(myBalanceSuper.deposit(50.00));
		System.out.println(myBalanceSuper.withdrawal(20.00));
		System.out.println(myBalanceSuper.getFirstName());
		System.out.println(myBalanceSuper.getLastName());
		System.out.println(myBalanceSuper.getAccountID());
		System.out.println(myBalanceSuper.getBalance());
		System.out.println(Arrays.toString(myBalanceSuper.accountSummary()));
		
		System.out.println("");

		System.out.println("SUBCLASS");
		CheckingAccount myBalanceSub = new CheckingAccount("John", "Doe", 987654321, 0.12);
		System.out.println(Arrays.toString(myBalanceSub.accountSummary()));
		System.out.println(Arrays.toString(myBalanceSub.displayAccount()));
		System.out.println(myBalanceSub.setFirstName("Jane"));
		System.out.println(myBalanceSub.setLastName("Dough"));
		System.out.println(myBalanceSub.setAccountID(123456789));
		System.out.println(myBalanceSub.deposit(12.00));
		System.out.println(myBalanceSub.processWithdrawal(200.00));
		System.out.println(myBalanceSub.deposit(520.00));
		System.out.println(myBalanceSub.getFirstName());
		System.out.println(myBalanceSub.getLastName());
		System.out.println(myBalanceSub.getAccountID());
		System.out.println(myBalanceSub.getBalance());
		System.out.println(Arrays.toString(myBalanceSub.accountSummary()));
		System.out.println(Arrays.toString(myBalanceSub.displayAccount()));
		
		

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