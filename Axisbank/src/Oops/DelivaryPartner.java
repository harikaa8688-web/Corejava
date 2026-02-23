package Oops;

public class DelivaryPartner {
	
	public void acceptorder() {
		
		System.out.println("Order accepted by restuarent..");
	}
	
	public void pickuporder() {
		System.out.println("Pickup order from Restuarent..");
	}
	
	public void deliverorder() {
		System.out.println("Deliver order by delivary partner..");
	}
	
	public static void main(String[] args) {
		
		DelivaryPartner dp=new DelivaryPartner();
		dp.acceptorder();
		dp.pickuporder();
		dp.deliverorder();
	}

}
