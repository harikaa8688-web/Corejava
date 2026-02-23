package Oops;

public class Cred extends Billdesk{
	
	
	public void upiPayment() {
		
		System.out.println("Cred upi Payments");
	}
	public void loans() {
		
		System.out.println("Cred loans payment");
	}
	public void cards() {
		System.out.println("Cred cards payment");
	}
	public void cibilscore() {
		
		System.out.println("Cred cibil score");
	}
	public static void main(String[] args) {
		Cred c= new Cred();
		c.upiPayment();
		c.loans();
		c.cards();
		c.cibilscore();
		c.paymentprocess();
	}

}
