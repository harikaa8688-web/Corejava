package Methods;

public class Shopping {
	
	int total;
	
	int billwithtax;
	
	public int mobiles() {
		int samsung=12000;
		int Iphone=45000;
		 total=samsung+Iphone;
		 billwithtax=tax(total);
		return billwithtax;		
	}

	public int electronics() {
		
		int Laptop=15000;
		int Tv=15000;
		 total=Laptop+Tv;
		 billwithtax=tax(total);
		return billwithtax;
	}
	
	public int tax(int bill) {
		int withtax=bill+1000;
		return withtax;
	}
	
	public void Totalbill() {
		
		int Mobilesbill=mobiles();
		System.out.println("Electronics bill::"+Mobilesbill);
		
		int Electronicsbill=electronics();
		System.out.println("Electronic bill::"+Electronicsbill);
		
		int Finalbill=Mobilesbill+Electronicsbill;
		System.out.println("Final bill::"+Finalbill);
	}
	
	public static void main(String[] args) {
		
		Shopping s1=new Shopping();
		s1.Totalbill();
	}
	
}
