package Oops;

public class Payment {
	
	// cash payment
	public void pay(String paymentType,int amount) {
		System.out.println("Paymenet Type::"+paymentType+"Amount::"+amount);
	}
	//card payment
	public void pay(String paymentType,int amount,long Cardnumber) {
		System.out.println("Payment Type::"+paymentType+" Amount::"+amount+ "Card Number::"+Cardnumber);
	}
	// UPI payment
	
	public void pay(String paymentType,int amount,String UpiId) {
		System.out.println("Payment Type::"+paymentType+"Amount::"+amount+ "Upi Id::"+UpiId);
	}

	public static void main(String[] args) {
		Payment p1 = new Payment();
		
		p1.pay("Cash", 600);
		p1.pay("Card", 1600, 123456789l);
		p1.pay("UPI", 8000, "harika@ybl");
	}
}
