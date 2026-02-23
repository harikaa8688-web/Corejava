package Oops;

public class CarDeliveryPartner extends DelivaryPartner{

	public void LargeOrderSupport() {
		
		System.out.println("Large order support Partner..");
	}
	
	public void deliverOrder() {
		
		System.out.println("Order deliver by car delivery partner..");
	}
	
	public static void main(String[] args) {
		CarDeliveryPartner cd=new CarDeliveryPartner();
		
		cd.acceptorder();
		cd.pickuporder();
		
		cd.LargeOrderSupport();
		cd.deliverOrder();
	}
}
