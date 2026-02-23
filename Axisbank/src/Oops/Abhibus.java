package Oops;

public class Abhibus implements PhonePay {

	// Classes allows to write normal method
	
	@Override
	public void ticketbooking() {
		String from="Guntur";
		String to="Banglore";
		String name="Harika";
		int ticketPrice= 1500;
		
		System.out.println("From::"+from);
		System.out.println("To::"+to);
		System.out.println("Name::"+name);
		System.out.println("Ticket Price::"+ticketPrice);
		System.out.println(Abhibus.id); // classname.variablename 
	}
	
	public static void main(String[] args) {
		Abhibus a= new Abhibus();
		a.ticketbooking();
	}

}
