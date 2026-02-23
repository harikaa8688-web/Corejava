package Practice;

public class Redbus implements Googlepay {
	
	public void Ticketbooking() {
		String from="Guntur";
		String to="Banglore";
		String name="Harika";
		int ticketPrice= 1500;
		
		System.out.println("From::"+from);
		System.out.println("To::"+to);
		System.out.println("Name::"+name);
		System.out.println("Ticket Price::"+ticketPrice);

	}
	public static void main(String[] args) {
		Redbus r = new Redbus();
		r.Ticketbooking();
		
		System.out.println(Googlepay.name);
		System.out.println(Googlepay.id);
	}

}
