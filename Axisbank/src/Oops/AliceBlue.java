package Oops;

public class AliceBlue extends NSE14{

	@Override
	public void brokeragecharges() {
		System.out.println("Alice blue charges 15");
	}
	
	public static void main(String[] args) {
		AliceBlue a= new AliceBlue();
		a.brokeragecharges();
		a.stockInfo();
		a.IPO();
		a.holidays();
	}

}
