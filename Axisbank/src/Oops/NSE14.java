package Oops;

public abstract class NSE14 {
	
	// hides the un-necessary data, shows necessary data
	// normal methods- implementation 
	public void stockInfo() {
		System.out.println("TCS,Wipro,Adobe,Jp Morgan,Zomato");
		
	}
	public void IPO() {
		System.out.println("Blinkit,Zepto,flipkarmindelivery,Amazon");
	}
	
	public void holidays() {
		System.out.println("jan26,aug15,may1");
	}
	
	// abstract methods-- data hiding
	public abstract void brokeragecharges();
	
	{
		System.out.println("NSE instance block");
	}
	
	static{
		System.out.println("NSE Static block");
		
	}
	
	public NSE14() {
		System.out.println("NSE constructor..");
	}
	public static void main(String[] args) {
		
	}
}
