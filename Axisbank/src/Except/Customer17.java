package Except;

public class Customer17 {
	
	int bill=500;
	public void payment(int amount) {
		if (bill<amount) {
			System.out.println("Payment success...");
		}else {
			System.out.println("Transaction failed..");
			
			//throw new InsufficienrFundsException();
			throw new InsufficienrFundsException("Add more amount");
		}
	}
   public static void main(String[] args) {
	   Customer17 c = new Customer17();
	   c.payment(100);
   }
}
