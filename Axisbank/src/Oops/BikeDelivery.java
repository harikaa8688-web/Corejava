package Oops;

public class BikeDelivery extends DelivaryPartner {

	public void Wearhelmet() {
		System.out.println("Bike delivery partner wear helmet..");
	}
	public void deliverOrder() {
		System.out.println("Oder delivar by bike delivary partner..");
	}
	public static void main(String[] args) {
		BikeDelivery bd=new BikeDelivery();
		
		bd.acceptorder();
		bd.pickuporder();
		
		bd.Wearhelmet();
		bd.deliverOrder();
	}
}
