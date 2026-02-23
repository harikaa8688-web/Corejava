package Oops;

public class CycledeliveryPartner extends DelivaryPartner {

	public void ecofriendly() {
		System.out.println("ecofriendly delivery partner..");
	}
	
	public void deliverOrder() {
		System.out.println("Oder deliver by cycle delivery partner..");
	}
	
	public static void main(String[] args) {
		CycledeliveryPartner cd=new CycledeliveryPartner();
		
		cd.acceptorder();
		cd.pickuporder();
		
		cd.ecofriendly();
		cd.deliverorder();
	}
}
