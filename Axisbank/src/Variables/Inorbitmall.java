package Variables;

public class Inorbitmall {
	
	int total=0;
	
	public int mobiles() {
		int Iphone=85000;
		int Realme=25000;
		int Oppo=14000;
		 total=Iphone+Realme+Oppo;
		return total;
	}

	public int electronics() {
	       int Laptop=32000;
	       int Tv=23000;
	       int Washingmachine=45000;
	        total=Laptop+Tv+Washingmachine;
	       return total;
	}
	
	public int appliances() {
		   int Fridge=12000;
		   int Ac=34000;
		   int Cot=22000;
		    total=Fridge+Ac+Cot;
		   return total;
		
		
	}
	public static void main(String[] args) {
		
		Inorbitmall i1=new Inorbitmall();
		
		
        System.out.println("Mobiles Bill::"+i1.mobiles());
		
        System.out.println("Electronc bill::"+i1.electronics());
		
        
        System.out.println("Appliances bill::"+i1.appliances());
        
        int totalappliancesbill=i1.appliances();
        
        int Totalelectronicsbill=i1.electronics();
        int Totalmobilebill=i1.mobiles();
        
        int Total=Totalmobilebill+Totalelectronicsbill+totalappliancesbill;
        System.out.println("Total Bill::"+Total);
	}
}

