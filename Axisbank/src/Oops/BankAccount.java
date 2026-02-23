package Oops;

public class BankAccount  {

	/*
	 * @Override public void fundtransfer() {
	 * System.out.println("Funds are transferring from the account"); }
	 * 
	 * @Override public void withdraw() {
	 * System.out.println("withdarw amount from account");
	 * 
	 * }
	 */
	public void dispute() {
		System.out.println("Dispute amount from account");
	}
	public static void main(String[] args) {
		BankAccount ba= new BankAccount();
		ba.dispute();
		
	}

}

// one child and multiple parent is called multiple inheritance.