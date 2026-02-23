package Oops;

public class Customer02 implements Bank {

	@Override
	public void name() {
		System.out.println("Account holder name");
		
	}

	@Override
	public void ifsc() {
		System.out.println("Bank IFSC code..... ");
				
	}

	@Override
	public void accNum() {
		System.out.println("Account number.....");
	}
	
	public static void main(String[] args) {
		Customer02 c= new Customer02();
		c.name();
		c.accNum();
		c.ifsc();
	}

}
