package Oops;

public interface PhonePay {
	
	// interface allows only abstract methods
	
	public static final int id=20;
	
	public void ticketbooking(); // declaration abstract methods

	public PhonePay() {
		
		// We can not create a constructor in interface
	}
	{
		// we can not create a instance block 
	}
	static{
		// we can not create a static block
	}
	
	
	public static void main(String[] args) {
		PhonePay p= new PhonePay(); // we can not create object 
	}
}
