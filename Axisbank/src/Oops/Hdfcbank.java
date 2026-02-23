package Oops;

public class Hdfcbank extends Cred{
	
	public void loans() {
		System.out.println("HDFC laons");
	}
	public void cards() {
		
		System.out.println("HDFC cards");
	}
    public void upiPayment() {
    	System.out.println("HDFC UPI Payment");
    }
    public void shopping() {
    	System.out.println("HDFC shopping");
    }
    
    public static void main(String[] args) {
		Hdfcbank hdfc= new Hdfcbank();
		hdfc.loans();
		hdfc.cards();
		hdfc.upiPayment();
		hdfc.shopping();
		hdfc.cibilscore();
		hdfc.paymentprocess();
		
	}
}
