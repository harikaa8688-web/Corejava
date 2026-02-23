package Oops;
   
                   // Single                    // Multiple   
public class Savingaccount extends BankAccount implements ATMservice,Onlineservice{   // Hybrid inheritance

	public void accountType() {
		System.out.println("Savings Account");
	}
	
	@Override
	public void fundtransfer() {
		System.out.println("Funds transfering using online service");
		
	}

	@Override
	public void withdraw() {
		System.out.println("amount withdraw using Atm service");
		
	}
	public static void main(String[] args) {
		Savingaccount s = new Savingaccount();
		s.accountType();
		s.dispute();
	}

}

// Hybrid inheritance= single inheritance+ multiple inheritance 